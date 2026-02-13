package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstTest extends BaseTest {

    @Test
    public void openHomePage() throws InterruptedException {
        driver.get("https://www.rockmark.hr");
        acceptCookiesIfPresent();

        Assert.assertFalse(driver.getTitle().isEmpty(), "Title is empty");

        Thread.sleep(5000);
    }
}
