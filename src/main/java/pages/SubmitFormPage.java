package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SubmitFormPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final By HEADING = By.xpath("//h3[text()='Form Submitted']");

    public SubmitFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getSubmittedValue(String fieldName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(HEADING));
        return driver.findElement(By.xpath(
                "//table[@id='submitted-data']//td[text()='" + fieldName + "']/following-sibling::td"
        )).getText();
    }
}

