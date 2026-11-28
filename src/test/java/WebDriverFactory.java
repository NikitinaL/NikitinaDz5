import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public class WebDriverFactory {

    public static WebDriver createDriver(String... arguments) {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        String remoteUrl = System.getProperty("remote.url");

        if (remoteUrl != null && !remoteUrl.isBlank()) {
            return createRemoteDriver(remoteUrl, browser, arguments);
        }

        switch (browser) {
            case "firefox": {
                FirefoxOptions options = new FirefoxOptions();
                for (String argument : arguments) {
                    options.addArguments(argument);
                }
                return new FirefoxDriver(options);
            }
            case "chrome": {
                ChromeOptions options = new ChromeOptions();
                for (String argument : arguments) {
                    options.addArguments(argument);
                }
                return new ChromeDriver(options);
            }
            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + browser
                        + ". Допустимые значения: chrome, firefox");
        }
    }

    private static WebDriver createRemoteDriver(String remoteUrl, String browser, String... arguments) {
        URL url;
        try {
            url = URI.create(remoteUrl).toURL();
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(
                    "Некорректный URL удалённого хоста: " + remoteUrl, e);
        }

        switch (browser) {
            case "firefox": {
                FirefoxOptions options = new FirefoxOptions();
                for (String argument : arguments) {
                    options.addArguments(argument);
                }
                return new RemoteWebDriver(url, options);
            }
            case "chrome": {
                ChromeOptions options = new ChromeOptions();
                for (String argument : arguments) {
                    options.addArguments(argument);
                }
                return new RemoteWebDriver(url, options);
            }
            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + browser
                        + ". Допустимые значения: chrome, firefox");
        }
    }
}
