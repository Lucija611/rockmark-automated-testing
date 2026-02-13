package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class CartTest extends BaseTest {

    @Test
    public void addProductToCartAndIncreaseQuantity() throws InterruptedException {
        HomePage home = new HomePage(driver);

        home.open();
        acceptCookiesIfPresent();
        home.searchFor("u2");
        Thread.sleep(2000);
        acceptCookiesIfPresent();
        Thread.sleep(2000);
        WebElement addToCart = driver.findElements(By.cssSelector(
                "a.add_to_cart_button, a.ajax_add_to_cart, a[href*='add-to-cart=']"
        )).get(0);

        addToCart.click();
        Thread.sleep(4000);
        driver.get("https://www.rockmark.hr/kosarica/");
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("/kosarica"), "Cart page didn't open");

        WebElement qtyInput = driver.findElement(By.cssSelector("input.qty, input[name^='cart'][type='number']"));
        qtyInput.click();
        qtyInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        qtyInput.sendKeys("2");

        try {
            WebElement updateBtn = driver.findElement(By.cssSelector("button[name='update_cart'], input[name='update_cart']"));
            updateBtn.click();
        } catch (Exception ignored) {
            qtyInput.sendKeys(Keys.ENTER);
        }

        Thread.sleep(2000);

        String value = driver.findElement(By.cssSelector("input.qty, input[name^='cart'][type='number']")).getAttribute("value");
        Assert.assertEquals(value, "2", "Quantity wasn't increased");

        Thread.sleep(3000);
    }
}