package org.pageObjects;

import org.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationPage extends AbstractComponent {

    WebDriver driver;

    public ConfirmationPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    By finalMessageLocator = By.xpath("//td/h1");

    @FindBy(xpath = "//td/h1")
    WebElement finalMessage;

    public String checkSuccessfulOrder(){

        waitForElementToAppear(finalMessageLocator);
        return finalMessage.getText();
    }
}
