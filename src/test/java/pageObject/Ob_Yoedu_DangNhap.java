package pageObject;

import common.CommonFunctions;
import io.appium.java_client.AppiumDriver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Ob_Yoedu_DangNhap {
    WebDriver driver;
    AppiumDriver appiumDriver;

    By Yoeduemail = By.name("email");
    By Yoedupassword = By.name("password");


    By btnLogin = By.xpath("//*[@id=\"root\"]/div/main/div/form/button");
    CommonFunctions commonFunctions = new CommonFunctions();
    int Timeout = Integer.parseInt(System.getProperty("objectTimeout").trim());

    public Ob_Yoedu_DangNhap(WebDriver driver) {
        if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            this.appiumDriver = (AppiumDriver) driver;
        } else {
            this.driver = driver;
        }
    }
    public void funcEnterInfomation(){
        try{
            if (System.getProperty("osName").trim().toLowerCase().contains("windows")){

                driver.findElement(Yoeduemail).sendKeys(System.getProperty("Yoedumail").trim());
                driver.findElement(Yoedupassword).sendKeys(System.getProperty("Yoedupassword").trim());

                driver.findElement(btnLogin).click();
            }

            if (System.getProperty("osName").trim().toLowerCase().contains("android")){

                appiumDriver.findElement(Yoeduemail).sendKeys(System.getProperty("Yoedumail").trim());
                appiumDriver.findElement(Yoedupassword).sendKeys(System.getProperty("Yoedupassword").trim());

//                appiumDriver.findElement(btnPurchaseFlight).click();
                WebElement button = appiumDriver.findElement(btnLogin);
                ((JavascriptExecutor)appiumDriver).executeScript("arguments[0].click();", button);
            }

        } catch(Exception e){
            Assert.fail(e.getMessage());
        }
    }
}

