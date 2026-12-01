package econsOnlineTests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.restassured.http.ContentType;
import io.restassured.http.Cookies;

import java.io.InputStream;
import java.util.Properties;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Cookie;
import java.util.*;


import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static io.restassured.RestAssured.given;

public class EconsAPIAuthTests {

    private Properties properties = new Properties();
    private EconsAuth testUser;

    @BeforeEach
    public void setUp() {

            try (InputStream input = getClass().getClassLoader().getResourceAsStream("testData.properties")) {
                if (input == null) throw new RuntimeException("Файл не найден!");
                properties.load(input);
            } catch (Exception e) {
                throw new RuntimeException("Ошибка чтения файла", e);
            }
            testUser= EconsAuth.builder()
                    .email(properties.getProperty("user.email"))
                    .password(properties.getProperty("user.password"))
                    .lang(properties.getProperty("user.lang"))
                    .build();
}

    @Test
    public void apiAuthTest(){
        Selenide.open("https://econs.online");

        String pageSource = WebDriverRunner.getWebDriver().getPageSource();
        String[] parts = pageSource.split("\"bitrix_sessid\":\"");
        String csrfToken = "";
        if (parts.length > 1) {
            csrfToken = parts[1].split("\"")[0];
        }

        Set<Cookie> cookiesBrowser = WebDriverRunner.getWebDriver().manage().getCookies();
        Map<String, String> authHeaders = new HashMap<>();
        authHeaders.put("referer", "https://econs.online/auth/?return_url=%2F\n");
        authHeaders.put("Origin","https://econs.online");
        authHeaders.put("authority","econs.online");
        authHeaders.put("x-bitrix-csrf-token", csrfToken);

        List<io.restassured.http.Cookie> raCoockies = new ArrayList<>();
        for(Cookie cookie : cookiesBrowser){
            io.restassured.http.Cookie temp = new io.restassured.http.Cookie
                    .Builder(cookie.getName(), cookie.getValue())
                    .setDomain(cookie.getDomain())
                    .setPath("/")
                    .build();
            raCoockies.add(temp);
        }

        Map<String, String> authCookies = given()
                .contentType(ContentType.JSON)
                .body(testUser)
                .headers(authHeaders)
                .cookies(new Cookies(raCoockies))
                .post("https://econs.online/local/ajax/auth.php?action=login")
                .then()
                .log().all()
                .extract().cookies();


        for (Map.Entry<String, String> entry : authCookies.entrySet()) {
            String cookieName = entry.getKey();
            String cookieValue = entry.getValue();

            Cookie seleniumCookie = new Cookie(cookieName, cookieValue, "econs.online", "/", null);
            WebDriverRunner.getWebDriver().manage().addCookie(seleniumCookie);
        }

        Selenide.refresh();
        $x("(//a[@href=\"/profile/\"])[1]").click();
        $x("//div[@class=\"user-profile__name\"]")
                .should(visible).should(Condition.text("John Smith"));
    }
}
