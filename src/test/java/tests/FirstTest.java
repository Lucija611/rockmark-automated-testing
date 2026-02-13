package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class FirstTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.rockmark.hr");

        try {
            driver.findElement(By.xpath("//*[contains(text(),'Slažem se')]")).click();
        } catch (Exception ignored) {

        }

    }

    @Test
    public void openHomePage() throws InterruptedException {
        String title = driver.getTitle();
        System.out.println("Title: " + title);
        Thread.sleep(5000);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
