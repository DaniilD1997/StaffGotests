package Selenoid;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static com.codeborne.selenide.Selenide.$x;

@ExtendWith(AllureLogsExtension.class)
public class SelenoidTests {

    @Test
    @BrowserType(browser = BrowserType.Browser.CHROME)
    public void selenoidTest(){
        Selenide.open("https://google.com");
        $x("//a[@aria-label='Почта ']").should(Condition.text("Почта"));
    }

    @Test
    @BrowserType(browser = BrowserType.Browser.CHROME, isRemote = true)
    public void selenoidTest1(){
        Selenide.open("https://google.com");
        $x("//div[@class=\"reoreore\"]").should(Condition.text("привет"));
    }
}
