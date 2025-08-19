package org.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.pageObjects.LandingPage;
import org.pageObjects.ProductCatalogue;
import org.pageObjects.CartPage;
import org.pageObjects.CheckoutPage;
import org.pageObjects.ConfirmationPage;
import org.testng.Assert;

import java.util.List;

public class SubmitOrderTest {

    public static void main(String[] args) {

        String email = "cristi_manea@gmail.com";
        String password = "Parola123";
        String productName = "ZARA COAT 3";

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        LandingPage landingPage = new LandingPage(driver);
        landingPage.goTo();
        ProductCatalogue productCatalogue = landingPage.loginApplication(email,password);

        List<WebElement> products = productCatalogue.getProductList();
        WebElement product = productCatalogue.getProductByName(products,productName);
        productCatalogue.addProductToCart(product);
        CartPage cartPage = productCatalogue.goToCartPage();

        boolean match = cartPage.checkProductsInCart(productName);
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.checkout();
        checkoutPage.selectCountry();
        ConfirmationPage confirmationPage = checkoutPage.placeOrder();

        String message = confirmationPage.checkSuccessfulOrder();
        Assert.assertEquals(message,"THANKYOU FOR THE ORDER.");
        driver.quit();
    }

}
