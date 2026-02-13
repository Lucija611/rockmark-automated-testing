package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class SearchTests extends BaseTest {

    @Test
    public void searchShouldNavigateToResults() throws InterruptedException {
        HomePage home = new HomePage(driver);

        home.open();
        acceptCookiesIfPresent();
        home.searchFor("u2");
        Assert.assertTrue(
                driver.getTitle().toLowerCase().contains("u2"),
                "This term isn't in the page title"
        );


        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("search")
                        || driver.getPageSource().toLowerCase().contains("search"),
                "Search did not navigate to results page");
        Thread.sleep(2000);
    }
}
