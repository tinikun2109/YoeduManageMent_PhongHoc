package pageObject;

import common.CommonFunctions;
import io.appium.java_client.AppiumDriver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class blazeDemoSelect {
    WebDriver driver;
    AppiumDriver appiumDriver;

    By cboFrom = By.name("fromPort");
    By cboTo = By.name("toPort");

    By btnFindFlight = By.xpath("//input[@value='Find Flights']");
    CommonFunctions commonFunctions = new CommonFunctions();
    int Timeout = Integer.parseInt(System.getProperty("objectTimeout").trim());

    public blazeDemoSelect(WebDriver driver) {
        if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            this.appiumDriver = (AppiumDriver) driver;
        } else {
            this.driver = driver;
        }
    }
    public void funcTionFindFlight(String strFrom, String strTo){
        try{
            if (System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver, cboFrom, Timeout);

                driver.findElement(cboFrom).click();
                new Select(driver.findElement(cboFrom)).selectByVisibleText(strFrom);

                commonFunctions.waitUntilElementLocated(driver, cboTo, Timeout);

                driver.findElement(cboTo).click();
                new Select(driver.findElement(cboTo)).selectByVisibleText(strTo);

                commonFunctions.waitUntilElementLocated(driver, btnFindFlight, Timeout);

                driver.findElement(btnFindFlight).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));
            }

            if (System.getProperty("osName").trim().toLowerCase().contains("android")){
                commonFunctions.waitUntilElementLocated(appiumDriver, cboFrom, Timeout);

                appiumDriver.findElement(cboFrom).click();
                new Select(appiumDriver.findElement(cboFrom)).selectByVisibleText(strFrom);

                commonFunctions.waitUntilElementLocated(appiumDriver, cboTo, Timeout);

                appiumDriver.findElement(cboTo).click();
                new Select(appiumDriver.findElement(cboTo)).selectByVisibleText(strTo);

                commonFunctions.waitUntilElementLocated(appiumDriver, btnFindFlight, Timeout);

                appiumDriver.findElement(btnFindFlight).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));
            }

        } catch(Exception e){
            Assert.fail(e.getMessage());
        }
    }
}

