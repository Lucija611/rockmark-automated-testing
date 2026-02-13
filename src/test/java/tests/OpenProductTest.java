package tests;

import base.BaseTest;
import pages.HomePage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenProductTest extends BaseTest {

    @Test
    public void openFirstProductFromSearch() throws InterruptedException {

        HomePage home = new HomePage(driver);

        home.open();
        acceptCookiesIfPresent();
        home.searchFor("u2");

        driver.findElement(By.cssSelector("a[href*='/trgovina/'][href*='/u2/']")).click();

        Thread.sleep(3000);

        Assert.assertFalse(
                driver.getTitle().isEmpty(),
                "Product page didn't open"
        );
    }

}
