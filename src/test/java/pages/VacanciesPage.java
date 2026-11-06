package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.ScrollIntoViewOptions.Block.end;
import static com.codeborne.selenide.ScrollIntoViewOptions.instant;
import static com.codeborne.selenide.Selenide.*;

public class VacanciesPage {

    private SelenideElement btnSearch= $x("//div[@class=\"v-input v-input--horizontal v-input--center-affix v-input--density-comfortable v-theme--light v-locale--is-ltr v-text-field\"]");
    private SelenideElement countSearch = $x("//span[contains(text(),\"Найден\")]");
    private SelenideElement btnFieldActivity= $x("//button[text()=\" Сфера деятельности \"]");
    private SelenideElement fieldListActivity = $x("//input[@placeholder=\"Выберите из списка\"]");
    private SelenideElement btnListActivity = $x("//i[@class=\"tabler-chevron-down v-icon notranslate v-theme--light v-icon--size-default v-icon--clickable v-autocomplete__menu-icon\"]");
    private SelenideElement searchString = $x("//div[@class=\"v-field__field\"]//input");
    private SelenideElement imageCover = $x("//div[contains(@class, 'v-responsive')]");
    private SelenideElement typeWork = $x("//button[text()=' Тип трудоустройства ']");
    private SelenideElement btnTypeWork = $x("//input[@aria-label=\"По трудовому кодексу РФ\"]");
    private SelenideElement location = $x("//button[text()=' Локация ']");
    private SelenideElement placeholderSub = $x("(//label[text()='Субъект РФ'])[1]");
    private SelenideElement btnLocation = $x("//div[@class=\"v-input v-input--horizontal v-input--center-affix v-input--density-comfortable v-theme--light v-locale--is-ltr v-text-field v-autocomplete v-autocomplete--single\"]");
    private SelenideElement btnNotIncome = $x("//input[@aria-label=\"Доход указан\"]");
    private ElementsCollection listLocation = $$("div.v-list-item-title");

    public VacanciesPage clickBtnSearch(){
        btnSearch.click();
        return this;
    }

    public VacanciesPage searchText(String textSearch){
        searchString.sendKeys(textSearch);
        countSearch.shouldHave(text("Найдено"), Duration.ofSeconds(10));
        return this;
    }

    public int actualCountSearch(){
       String textVacancies = countSearch.getText();
       String textCountVacancies = textVacancies.replaceAll("\\D+","");
       int actualCountVacancies = Integer.parseInt(textCountVacancies);
       return actualCountVacancies;
    }

    public VacanciesPage setFilterIncome(){
        imageCover.should(visible, Duration.ofSeconds(15));
        btnNotIncome.click();
        return this;
    }

    public VacanciesPage setFilterTypeWork(){
        typeWork.click();
        btnTypeWork.click();
        return this;
    }

    public VacanciesPage setFilterActivity(String text){
        btnFieldActivity.click();
        fieldListActivity.click();
        btnListActivity.click();
        btnListActivity.scrollIntoView(instant().block(end)).click();
        listLocation.find(Condition.text(text)).click();
        return this;
    }

    public VacanciesPage setFilterLocation(String region){
        location.click();
        placeholderSub.shouldBe(visible);
        btnLocation.scrollIntoView(instant().block(end));
        btnLocation.click();
        listLocation.find(Condition.text(region)).click();
        return this;
    }
}