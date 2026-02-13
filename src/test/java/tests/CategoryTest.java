package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class CategoryTest extends BaseTest {

    @Test
    public void openBooksCategory() throws InterruptedException {
        HomePage home = new HomePage(driver);

        home.open();
        acceptCookiesIfPresent();

        driver.findElement(By.cssSelector("div[data-x-toggle='1']")).click();
        Thread.sleep(1000);

        driver.findElement(By.cssSelector("a[href='/kategorija-proizvoda/knjige/']")).click();
        Thread.sleep(2000);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("knjige"),
                "Books category did not open"
        );
    }
}
