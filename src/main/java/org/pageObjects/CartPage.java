package org.pageObjects;

import org.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AbstractComponent {
    WebDriver driver;

    public CartPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css = ".cartSection h3")
    List<WebElement> cartProducts;

    @FindBy(css = ".totalRow button")
    WebElement checkoutButton;

    By cartPageElement = By.cssSelector(".cartSection h3");

    public boolean checkProductsInCart(String productName){
        waitForElementToAppear(cartPageElement);
        return cartProducts.stream().anyMatch(cp->cp.getText().equalsIgnoreCase(productName));
    }

    public CheckoutPage checkout(){
        checkoutButton.click();
        return new CheckoutPage(driver);
    }
}
