package Selenoid;

import com.codeborne.selenide.*;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class BrowserTypeAnnotationProcessing implements BeforeAllCallback, BeforeEachCallback {
    private static final ExtensionContext.Namespace space = ExtensionContext.Namespace
            .create(BrowserTypeAnnotationProcessing.class);

    @Override
    public void beforeAll(ExtensionContext extensionContext) {
        BrowserType annotation = extensionContext.getRequiredTestClass().getAnnotation(BrowserType.class);
        extensionContext.getStore(space).put("annotation", annotation);
    }

    private Capabilities getCaps(BrowserType type){
        switch (type.browser()){
            case CHROME:
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.setCapability("browserVersion", "128.0");
                return chromeOptions;
            case FIREFOX:
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.setCapability("browserVersion", "125.0");
                return firefoxOptions;
            default: throw new IllegalArgumentException("Bad Browser type");
        }
    }

    @Override
    public void beforeEach(ExtensionContext extensionContext) throws MalformedURLException {
        BrowserType methodAnnotation = extensionContext.getRequiredTestMethod().getAnnotation(BrowserType.class);
        BrowserType classAnnotation = extensionContext.getStore(space).get("annotation", BrowserType.class);
        if(methodAnnotation == null){
            methodAnnotation = classAnnotation;
        }
        if (methodAnnotation != null) {
            if(methodAnnotation.isRemote()){
                RemoteWebDriver remoteWebDriver = createSelenoidDriver(methodAnnotation);
                WebDriverRunner.setWebDriver(remoteWebDriver);
            }
            else {
                WebDriver localWebDriver = createLocalDriver(methodAnnotation);
                WebDriverRunner.setWebDriver(localWebDriver);
            }
        }
    }

    private RemoteWebDriver createSelenoidDriver(BrowserType browserType) throws MalformedURLException {
//        DesiredCapabilities capabilities = new DesiredCapabilities();
//        Map<String, Object> selenoidOptions = new HashMap<>();
//        selenoidOptions.put("enableVNC", true);
//        capabilities.setCapability("selenoid:options", selenoidOptions);
//        capabilities.merge(getCaps(browserType));
//        RemoteWebDriver remoteWebDriver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);
//        remoteWebDriver.setFileDetector(new LocalFileDetector());
//        return remoteWebDriver;
        String hubUrl = System.getProperty("host", "http://localhost:4444/wd/hub");
        DesiredCapabilities capabilities = new DesiredCapabilities();
        Map<String, Object> selenoidOptions = new HashMap<>();
        selenoidOptions.put("enableVNC", true);
        capabilities.setCapability("selenoid:options", selenoidOptions);
        capabilities.merge(getCaps(browserType));
        RemoteWebDriver remoteWebDriver = new RemoteWebDriver(new URL(hubUrl), capabilities);
        remoteWebDriver.setFileDetector(new LocalFileDetector());
        System.out.println("Selenoid hub URL = " + hubUrl);
        return remoteWebDriver;
    }

    private WebDriver createLocalDriver(BrowserType browserType) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--headless");
        SelenideConfig config = new SelenideConfig()
                .browser(browserType.browser().name().toLowerCase())
                .browserCapabilities(options);
        SelenideDriver driver = new SelenideDriver(config);
        return driver.getAndCheckWebDriver();
    }

}
