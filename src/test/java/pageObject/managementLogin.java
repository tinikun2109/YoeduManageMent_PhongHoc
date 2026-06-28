package pageObject;

import common.CommonFunctions;
import io.appium.java_client.AppiumDriver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class managementLogin {
    WebDriver driver;
    AppiumDriver appiumDriver;

    By userName = By.name("email");
    By passWord = By.name("password");
    By btnLogin = By.xpath("//button[@type='button']");
    //    By btnLogin = By.xpath("//button[text()='Đăng nhập']");
    CommonFunctions commonFunctions= new CommonFunctions();

    int intTimeOut= Integer.parseInt(System.getProperty("objectTimeout").trim());

    public managementLogin(WebDriver driver) {

        if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            this.appiumDriver = (AppiumDriver) driver;
        } else {
            this.driver = driver;
        }
    }

    public void funcEnterInformation() {
        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver,btnLogin,intTimeOut); //wait for element fromPort loaded ( located, can interact w/ ) in about 60s

                driver.findElement(userName).sendKeys(System.getProperty("username").trim());
                driver.findElement(passWord).sendKeys(System.getProperty("password").trim());

                driver.findElement(btnLogin).click();

//                WebElement button = driver.findElement(btnLogin);
//                ((JavascriptExecutor)driver).executeScript("arguments[0].click();",button);
            }

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }
}
