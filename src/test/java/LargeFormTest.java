import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.LargeFormPage;
import pages.SubmitFormPage;

public class LargeFormTest {
    private static final Logger log = LogManager.getLogger(LargeFormTest.class);

    private static final String BASE_URL = System.getProperty("base.url",
            "https://the-internet.herokuapp.com");

    private static final String LOGIN = System.getProperty("login", "otus@gmail.com");
    private static final String PASSWORD = System.getProperty("password", "qwerty");
    private static final String CONFIRM_PASSWORD = System.getProperty("confirmPassword", "qwerty");

    private static final boolean HEADLESS = Boolean.parseBoolean(System.getProperty("headless", "true"));

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.createDriver(HEADLESS ? "--headless=new" : "--start-maximized");
        log.info("Браузер запущен (headless=" + HEADLESS + ")");
    }

    @AfterEach
    public void close() {
        if (driver != null) {
            driver.quit();
        }
        log.info("Браузер закрыт");
    }

    @Test
    public void largeFormTest() {
        log.info("=== Заполнение большой формы ===");
        LargeFormPage formPage = new LargeFormPage(driver);
        formPage.open(BASE_URL + "/large_form");
        log.info("Открыта страница: " + BASE_URL + "/large_form");

        Assertions.assertEquals(PASSWORD, CONFIRM_PASSWORD,
                "Пароль и его подтверждение не совпадают");
        log.info("Пароль и подтверждение совпадают");

        formPage.enterFirstName("Lyudmila");
        formPage.enterLastName("Nikitina");
        formPage.enterEmail(LOGIN);
        formPage.enterPassword(PASSWORD);
        formPage.enterNickname("qa");
        formPage.enterBirthday("1987-09-12");
        formPage.enterAge("39");
        formPage.selectCountry("de");
        formPage.selectLanguages("English", "German");
        formPage.enterBio("Crossfit");
        formPage.selectContactByValue("phone");
        formPage.checkInterest("testing");
        formPage.checkInterest("automation");
        formPage.setExperience("5");
        formPage.setColor("#00ff00");
        formPage.acceptTerms();
        log.info("Все поля формы заполнены");

        formPage.submit();
        log.info("Форма отправлена");

        SubmitFormPage resultPage = new SubmitFormPage(driver);
        Assertions.assertEquals("Lyudmila", resultPage.getSubmittedValue("first_name"));
        Assertions.assertEquals("Nikitina", resultPage.getSubmittedValue("last_name"));
        Assertions.assertEquals(LOGIN, resultPage.getSubmittedValue("email"));
        Assertions.assertEquals("qa", resultPage.getSubmittedValue("nickname"));
        Assertions.assertEquals("1987-09-12", resultPage.getSubmittedValue("birthday"));
        Assertions.assertEquals("39", resultPage.getSubmittedValue("age"));
        Assertions.assertEquals("de", resultPage.getSubmittedValue("country"));
        Assertions.assertEquals("English, German", resultPage.getSubmittedValue("languages"));
        Assertions.assertEquals("Crossfit", resultPage.getSubmittedValue("bio"));
        Assertions.assertEquals("phone", resultPage.getSubmittedValue("contact"));
        Assertions.assertEquals("testing, automation", resultPage.getSubmittedValue("interests"));
        Assertions.assertEquals("5", resultPage.getSubmittedValue("experience"));
        Assertions.assertEquals("#00ff00", resultPage.getSubmittedValue("color"));
        Assertions.assertEquals("accepted", resultPage.getSubmittedValue("terms"));
        log.info("Все введённые данные корректно отобразились на странице результата");
    }
}