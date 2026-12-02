package pages;

import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Assertions;

import static com.codeborne.selenide.Selenide.*;

public class NewsFeedPage {
    private SelenideElement viewsCount = $x("//span[@class=\"text-secondary text-body-1\"]");
    private SelenideElement btnCheckNews = $x("//span[text()='Подробнее... ']");

    public NewsFeedPage clickBtnNews(){
        btnCheckNews.click();
        return this;
    }

    public NewsFeedPage assertGetPageViewsCount(){
        int views = Integer.parseInt(viewsCount.getText());
        System.out.println(views);
        refresh();
        int newViews = Integer.parseInt(viewsCount.getText());
        System.out.println(newViews);
        Assertions.assertTrue(views<newViews);
        return this;
    }
}
