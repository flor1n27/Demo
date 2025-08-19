package org.TestComponents;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.pageObjects.LandingPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

import java.util.Properties;

public class BaseTest {

    public WebDriver driver;
    public LandingPage landingPage;

    public WebDriver initializeDriver() throws IOException {

        Properties prop = new Properties();
        FileInputStream file = new FileInputStream("src/main/java/org/resources/GlobalData.properties");
        String browserName;
        prop.load(file);
        if(System.getProperty("browser")!=null){
            browserName = System.getProperty("browser");
        }
        else {
            browserName = prop.getProperty("browser");
        }

        if (browserName.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        }
        else  if (browserName.equalsIgnoreCase("firefox")){
            driver = new FirefoxDriver();

        }
        else  if (browserName.equalsIgnoreCase("edge")){
            driver = new EdgeDriver();
        }
        driver.manage().window().maximize();

        return driver;
    }

    @BeforeMethod
    public LandingPage launchApplication() throws IOException {
        driver=initializeDriver();
        landingPage = new LandingPage(driver);
        landingPage.goTo();
        return landingPage;
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

    public String getScreenshot(String testCaseName, WebDriver driver) throws IOException{
        TakesScreenshot ts = (TakesScreenshot)driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File file = new File("reports/"+testCaseName+".png");
        FileUtils.copyFile(source,file);

        return "reports/"+testCaseName+".png";
    }

}
