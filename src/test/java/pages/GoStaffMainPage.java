package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.ScrollIntoViewOptions.Block.end;
import static com.codeborne.selenide.ScrollIntoViewOptions.instant;
import static com.codeborne.selenide.Selenide.*;

public class GoStaffMainPage {
    private SelenideElement btnLK= $x("//button[@class=\"v-btn v-btn--elevated v-theme--light bg-primary v-btn--density-default v-btn--size-default v-btn--variant-elevated app-customizer-toggler\"]");
    private SelenideElement btnResetPassword = $x("//a[@class=\"cursor-pointer text-primary\"]");
    private SelenideElement mailBox = $x("//input[@class=\"v-field__input\"]");
    private SelenideElement btnSendStatus = $x("//button[@class=\"v-btn v-btn--block v-btn--elevated v-theme--light bg-primary v-btn--density-default v-btn--size-default v-btn--variant-elevated\"]");
    private SelenideElement sendOS = $x("//p[@class=\"text-center text-success text-body-1 mb-0\"]");
    private SelenideElement btnTheme = $x("//i[contains(@class, 'tabler-device-laptop')]");
    private SelenideElement listTheme = $x("//div[contains(@class, 'v-overlay')]");
    private SelenideElement btnDarkTheme = $x("//div[@class='v-list-item v-list-item--link v-theme--light v-list-item--density-compact v-list-item--one-line rounded-0 v-list-item--variant-text text-capitalize'][2]");
    private SelenideElement checkColor =   $(":root");
    private SelenideElement btnOpenNewsFeed = $x("//span[text()=' Все новости ']");
    private SelenideElement btnVacancies = $x("//span[text()='Вакансии']");
    private SelenideElement btnRegister = $x("//a[text()=' Зарегистрироваться ']");
    private SelenideElement fieldEmail = $x("//input[@type=\"email\"]");
    private SelenideElement fieldPassword = $x("//input[@type=\"password\"]");
    private SelenideElement btnSignUp = $x("//button[@class=\"v-btn v-btn--block v-btn--disabled v-theme--light bg-primary v-btn--density-default v-btn--size-default v-btn--variant-elevated\"]");
    private SelenideElement errorRegisterEmail = $x("(//div[@class=\"v-messages\"]//div[text()='Обязательное поле'])[1]");
    private SelenideElement fieldCircles = $x("//ul[@class=\"circles\"]");



    public GoStaffMainPage resetLKTest(){
        fieldCircles.should(visible,enabled);
        btnLK.click();
        return this;

    }
    public GoStaffMainPage clickResetPassword(){
        btnResetPassword.click();
        return this;
    }

    public GoStaffMainPage checkMailBox(String email){
        mailBox.click();
        mailBox.sendKeys(email);
        return this;
    }

    public GoStaffMainPage sendEmail(){
        btnSendStatus.click();
        return this;
    }

    public void assertResetPassword(String textSuccessEmail){
        sendOS.should(Condition.text(textSuccessEmail));
    }

    public GoStaffMainPage listTopics(){
        fieldCircles.should(visible);
        btnTheme.click();
        return this;
    }

    public GoStaffMainPage darkTheme(){
        btnDarkTheme.click();
        return this;
    }

    public void assertPageColor(String propertyName, String expectedColorTheme){
        checkColor.should(cssValue(propertyName, expectedColorTheme));
    }

    public NewsFeedPage openNewsFeedPage(){
        btnOpenNewsFeed.click();
        return new NewsFeedPage();
    }

    public VacanciesPage openVacanciesPage(){
        btnVacancies.click();
        executeJavaScript("document.body.style.zoom = '100%'");
        return new VacanciesPage();
    }

    public GoStaffMainPage clickRegister(){
        btnRegister.click();
        return this;
    }

    public GoStaffMainPage clickEmailRegister(){
        fieldEmail.click();
        return this;
    }

    public GoStaffMainPage clickPasswordRegister(){
        fieldPassword.click();
        return this;
    }

    public GoStaffMainPage clickBtnRegister(){
        btnSignUp.click();
        return this;
    }

    public void assertRequired(String errorText){
        errorRegisterEmail.should(Condition.text(errorText));
    }





}
