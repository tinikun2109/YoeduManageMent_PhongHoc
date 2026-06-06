package pageObject;

import common.CommonFunctions;
import io.appium.java_client.AppiumDriver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class blazeDemoChoose {
    WebDriver driver;
    AppiumDriver appiumDriver;


    By btnChooseThisFlight = By.xpath("(//input[@value='Choose This Flight'])[2]");
    CommonFunctions commonFunctions = new CommonFunctions();
    int Timeout = Integer.parseInt(System.getProperty("objectTimeout").trim());

    public blazeDemoChoose(WebDriver driver) {
        if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            this.appiumDriver = (AppiumDriver) driver;
        } else {
            this.driver = driver;
        }
    }
    public void funcClickButton(){
        try{
            if (System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver, btnChooseThisFlight, Timeout);

                driver.findElement(btnChooseThisFlight).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));
            }
            if (System.getProperty("osName").trim().toLowerCase().contains("android")){
                commonFunctions.waitUntilElementLocated(appiumDriver, btnChooseThisFlight, Timeout);

                appiumDriver.findElement(btnChooseThisFlight).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));
            }
        } catch(Exception e){
            Assert.fail(e.getMessage());
        }
    }
}

