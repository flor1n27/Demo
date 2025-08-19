package org.tests;

import org.TestComponents.BaseTest;
import org.openqa.selenium.WebElement;
import org.pageObjects.*;
import org.testng.Assert;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import java.util.List;

public class SubmitOrderV2Test extends BaseTest {

    @Test()
    @Parameters({"email", "password","productName"})
    public void submitOrder(String email, String password, String productName){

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
        Assert.assertEquals(message,"THANKOU FOR THE ORDER.");

    }

    @Test(dependsOnMethods = {"submitOrder"})
    @Parameters({"email","password","productName"})
    public void orderHistoryTest(String email, String password, String productName){

        ProductCatalogue productCatalogue = landingPage.loginApplication(email,password);
        OrderPage orderPage = productCatalogue.goToOrderPage();
        Assert.assertTrue(orderPage.verifyOrderDisplay(productName));


    }
}
