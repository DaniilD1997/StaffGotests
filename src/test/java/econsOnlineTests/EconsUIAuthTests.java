package econsOnlineTests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;

public class EconsUIAuthTests {
    private String login;
    private String pass;

    @BeforeEach
    void loadCredentials() {
        login = "qwe921301123q@gmail.com"; //login = System.getenv("USER_LOGIN");
        pass = "Qwerty1!"; //System.getenv("USER_PASS");
    }

    @Test
    public void uiAuthTests(){
        Selenide.open("https://econs.online");
        $x("//p[text()='Войти']").click();
        //$x("//div[@class=\"login-page__content\"]").should(clickable, visible,enabled);
        $x("//input[@id=\"auth_email\"]").sendKeys(login);
        $x("//input[@id=\"auth_password\"]").sendKeys(pass);
        $x("//button[@class=\"login-page__submit-btn btn\"]").click();
        $x("//p[text()='Мой профиль']").click();
        $x("//div[@class=\"user-profile__name\"]")
                .should(visible).should(Condition.text("John Smith"));
    }
}
