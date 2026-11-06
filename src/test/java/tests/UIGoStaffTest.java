package tests;

import Selenoid.AllureLogsExtension;
import Selenoid.BrowserType;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.GoStaffMainPage;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Map;

@Tag("UI")
@ExtendWith(AllureLogsExtension.class)
@BrowserType(browser = BrowserType.Browser.CHROME, isRemote = false)
public class UIGoStaffTest {
    GoStaffMainPage goStaffMainPage = new GoStaffMainPage();

    @BeforeAll
    public static void setWindowBrowser(){
        Configuration.browserSize = "1920x1080";
        ChromeOptions options = new ChromeOptions();
        options.setCapability("goog:loggingPrefs", Map.of("browser", "ALL"));
        Configuration.browserCapabilities = options;
    }

    @BeforeEach
    public void openPage(){
        Selenide.open("https://staff-go.ru");
        WebDriverRunner.getWebDriver().manage().window().maximize();
    }

    @Test
    @DisplayName("Восстановление пароля")
    @Severity(SeverityLevel.NORMAL)
    public void resetPasswordTest(){
        String extendedEmail = "test@mail.ru";
        String expectedText = "Сообщение успешно отправлено на указанный электронный адрес1";
        goStaffMainPage.resetLKTest()
                .clickResetPassword()
                .checkMailBox(extendedEmail)
                .sendEmail()
                .assertResetPassword(expectedText);
    }

    @Test
    @DisplayName("Изменение темы страницы на тёмную")
    @Severity(SeverityLevel.MINOR)
    public void switchThemeTest(){
        String color = "dark";
        String propertyName = "color-scheme";
        goStaffMainPage.listTopics()
                .darkTheme()
                .assertPageColor(propertyName, color);
    }

    @ParameterizedTest
    @CsvSource({"Повар","Горничная","Администратор"})
    @DisplayName("Поиск вакансий")
    @Severity(SeverityLevel.NORMAL)
    public void searchTest(String text){
        int actualCount= goStaffMainPage.openVacanciesPage()
                .clickBtnSearch()
                .searchText(text)
                .actualCountSearch();
        Assertions.assertTrue(actualCount > 0);
    }

    @Test
    @DisplayName("Количество просмотров новости")
    @Severity(SeverityLevel.MINOR)
    public void countViewsInNewsTest(){
        goStaffMainPage.openNewsFeedPage()
                .clickBtnNews()
                .assertGetPageViewsCount();
    }

    @Test
    @DisplayName("Настройка фильтров для поиска")
    @Severity(SeverityLevel.NORMAL)
    public void filterActivityTest(){
        String actualActivity = "Рестораны и общепит";
        String actualRegion = "Краснодарский край";
        int actualCountSearh = goStaffMainPage.openVacanciesPage()
                .setFilterIncome()
                .setFilterTypeWork()
                .setFilterActivity(actualActivity)
                .setFilterLocation(actualRegion)
                .actualCountSearch();
        Assertions.assertEquals(2, actualCountSearh);
    }

    @Test
    @DisplayName("Обязательность заполнения логина")
    @Severity(SeverityLevel.MINOR)
    public void registrationTest(){
        String errorText = "Обязательное поле";
        goStaffMainPage.resetLKTest()
                .clickRegister()
                .clickEmailRegister()
                .clickPasswordRegister()
                .assertRequired(errorText);
    }
}
