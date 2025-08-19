package org.pageObjects;

import org.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends AbstractComponent {
    WebDriver driver;
    public CheckoutPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css = "input[placeholder='Select Country']")
    WebElement selectCountry;

    @FindBy(css = ".action__submit")
    WebElement placeOrder;

    By britishIndianOceanTerritory = By.xpath("(//button[contains(@class,'ta-item')])[1]");

    @FindBy(xpath = "(//button[contains(@class,'ta-item')])[1]")
    WebElement selectedCountry;



    public void selectCountry(){

        Actions a = new Actions(driver);
        a.moveToElement(selectCountry).click().sendKeys("India").build().perform();
        waitForElementToAppear(britishIndianOceanTerritory);
        selectedCountry.click();
    }
    public ConfirmationPage placeOrder(){

        placeOrder.click();
        return new ConfirmationPage(driver);
    }


}
