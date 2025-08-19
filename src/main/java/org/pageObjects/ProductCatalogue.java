package org.pageObjects;

import org.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductCatalogue extends AbstractComponent {
    WebDriver driver;

    public ProductCatalogue(WebDriver driver){

        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css=".mb-3")
    List<WebElement> products;

    @FindBy(css = ".ng-animating")
    WebElement animation;

    By productsBy = By.cssSelector(".mb-3");
    By addToCart = By.xpath("//button[text()=' Add To Cart']");
    By toastMessage = By.cssSelector("#toast-container");

    public List<WebElement> getProductList(){

        waitForElementToAppear(productsBy);
        return products;
    }

    public WebElement getProductByName(List<WebElement> products, String productName){
        return products.stream()
                .filter(prod->prod.findElement(By.cssSelector("b")).getText().equals(productName))
                .findFirst().orElse(null);
    }

    public void addProductToCart(WebElement product){

        waitForElementToAppear(addToCart);
        product.findElement(addToCart).click();
        waitForElementToAppear(toastMessage);
        waitForElementToDisappear(animation);

    }



}
