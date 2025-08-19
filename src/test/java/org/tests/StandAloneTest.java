package org.tests;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;


public class StandAloneTest
{
    public static void main( String[] args )
    {
        String email = "cristi_manea@gmail.com";
        String password = "Parola123";
        String product = "ZARA COAT 3";

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");
        driver.findElement(By.cssSelector("#userEmail")).sendKeys(email);
        driver.findElement(By.cssSelector("#userPassword")).sendKeys(password);
        driver.findElement(By.id("login")).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Add To Cart']")));
        List<WebElement> products = driver.findElements(By.cssSelector(".col-lg-4"));
        WebElement result = products.stream()
                                .filter(prod->prod.findElement(By.tagName("b"))
                                .getText()
                                .equals(product))
                                .findFirst().orElse(null);

        assert result != null;
        result.findElement(By.xpath("//button[text()=' Add To Cart']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
        driver.findElement(By.xpath("//nav/ul/li[4]/button")).click();

//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3")));
//
//        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
//        boolean match = cartProducts.stream().anyMatch(cp->cp.getText().equalsIgnoreCase(product));
//        Assert.assertTrue(match);
//
//        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".totalRow button")));
//        driver.findElement(By.cssSelector(".totalRow button")).click();
//
//        WebElement selectCountry = driver.findElement(By.cssSelector("input[placeholder='Select Country']"));
//        wait.until(ExpectedConditions.elementToBeClickable(selectCountry));
//        Actions a = new Actions(driver);
//        a.moveToElement(selectCountry).click().sendKeys("India").build().perform();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(@class,'ta-item')])[1]")));
//        driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[1]")).click();
//        driver.findElement(By.cssSelector(".action__submit")).click();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td/h1")));
//        String finalMessage = driver.findElement(By.xpath("//td/h1")).getText();
//        Assert.assertEquals(finalMessage,"THANKYOU FOR THE ORDER.");
//        driver.quit();
    }
}

