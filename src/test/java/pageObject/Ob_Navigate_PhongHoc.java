package pageObject;

import common.CommonFunctions;
import io.appium.java_client.AppiumDriver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Ob_Navigate_PhongHoc {
    WebDriver driver;
    AppiumDriver appiumDriver;


    By btnMenu = By.xpath("//div[contains(@class, 'menu-icon')]");

    CommonFunctions commonFunctions = new CommonFunctions();
    int Timeout = Integer.parseInt(System.getProperty("objectTimeout").trim());

    public Ob_Navigate_PhongHoc(WebDriver driver) {
        if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            this.appiumDriver = (AppiumDriver) driver;
        } else {
            this.driver = driver;
        }
    }
    public void funcTionNavigatePhongHoc(){
        try{
            if (System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver, btnMenu, Timeout);
                driver.findElement(btnMenu).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));

            }

            if (System.getProperty("osName").trim().toLowerCase().contains("android")){
                commonFunctions.waitUntilElementLocated(appiumDriver, btnMenu, Timeout);
                appiumDriver.findElement(btnMenu).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));

            }

        } catch(Exception e){
            Assert.fail(e.getMessage());
        }
    }
}

