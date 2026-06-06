package pageObject;

import common.CommonFunctions;
import io.appium.java_client.AppiumDriver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Ob_Navigate_PhongHoc2 {
    WebDriver driver;
    AppiumDriver appiumDriver;


    By btnDulieunen = By.xpath("//p[text()='Dữ liệu nền']");

    By btnPhongHoc = By.xpath("//*[text()='Phòng học']");

    CommonFunctions commonFunctions = new CommonFunctions();
    int Timeout = Integer.parseInt(System.getProperty("objectTimeout").trim());

    public Ob_Navigate_PhongHoc2(WebDriver driver) {
        if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            this.appiumDriver = (AppiumDriver) driver;
        } else {
            this.driver = driver;
        }
    }
    public void funcTionNavigatePhongHoc2(){
        try{
            if (System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver, btnDulieunen, Timeout);
                driver.findElement(btnDulieunen).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));

                commonFunctions.waitUntilElementLocated(driver, btnPhongHoc, Timeout);
                driver.findElement(btnPhongHoc).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));
            }

            if (System.getProperty("osName").trim().toLowerCase().contains("android")){
                commonFunctions.waitUntilElementLocated(appiumDriver, btnDulieunen, Timeout);
                appiumDriver.findElement(btnDulieunen).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));

                commonFunctions.waitUntilElementLocated(appiumDriver, btnPhongHoc, Timeout);
                appiumDriver.findElement(btnPhongHoc).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));

            }

        } catch(Exception e){
            Assert.fail(e.getMessage());
        }
    }
}

