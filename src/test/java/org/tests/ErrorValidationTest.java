package org.tests;

import org.TestComponents.BaseTest;
import org.openqa.selenium.WebElement;
import org.pageObjects.CartPage;
import org.pageObjects.ProductCatalogue;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

public class ErrorValidationTest extends BaseTest {

    @DataProvider(name = "invalidLoginJsonData")
    public Object[][] getDataJsonData(){

        HashMap<String,String> map1 = new HashMap<>();
        map1.put("email","email1@gmail.com");
        map1.put("password","12312312312");

        HashMap<String,String> map2 = new HashMap<>();
        map2.put("email","email2@gmail.com");
        map2.put("password","112312312");

        HashMap<String,String> map3 = new HashMap<>();
        map3.put("email","email3@gmail.com");
        map3.put("password","112312312");

        return new Object[][] {
                {map1},
                {map2},
                {map3}
        };
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] getData(){


        HashMap<String,String> map1 = new HashMap<>();
        map1.put("email","email1@gmail.com");
        map1.put("password","12312312312");

        HashMap<String,String> map2 = new HashMap<>();
        map2.put("email","email2@gmail.com");
        map2.put("password","112312312");

        HashMap<String,String> map3 = new HashMap<>();
        map3.put("email","email3@gmail.com");
        map3.put("password","112312312");

        return new Object[][] {
                {map1},
                {map2},
                {map3}
        };
    }


    @Test(groups = {"ErrorHandling"},dataProvider = "invalidLoginData")
    public void loginErrorValidation(HashMap<String,String> credentials){

        landingPage.loginApplication(credentials.get("email"),credentials.get("password"));
        String errorMessage = landingPage.getErrorMessage();
        Assert.assertEquals(errorMessage,"Incorrect email or password.");
    }

    @Test(groups = {"ErrorHandling"})
    public void productErrorValidations(){
        String email = "cristi_manea@gmail.com";
        String password = "Parola123";
        String productName = "ZARA COAT 3";

        ProductCatalogue productCatalogue = landingPage.loginApplication(email,password);

        List<WebElement> products = productCatalogue.getProductList();
        WebElement product = productCatalogue.getProductByName(products,productName);
        productCatalogue.addProductToCart(product);
        CartPage cartPage = productCatalogue.goToCartPage();

        boolean match = cartPage.checkProductsInCart("ZARA COAT33");
        Assert.assertFalse(match);
    }
}
