package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.WebElement;

public class HomePage {

    private final WebDriver driver;

    private final By searchIcon = By.cssSelector("div[data-x-toggle='1']");
    private final By searchInput = By.cssSelector("input[id^='dgwt-wcas-search-input']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://www.rockmark.hr");
    }

    public void searchFor(String keyword) {
        driver.findElement(searchIcon).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));

        input.click();
        input.clear();
        input.sendKeys(keyword, Keys.ENTER);
    }
}
