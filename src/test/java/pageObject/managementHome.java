package pageObject;

import common.CommonFunctions;
import io.appium.java_client.AppiumDriver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class managementHome {
    WebDriver driver;
    AppiumDriver appiumDriver;

    By btnSidebar = By.xpath("//div[contains(@class,'header')]//div[contains(@class,'menu-icon')]");
    By btnDuLieuNen = By.xpath("//div[@class='sidebar-menu--item'][1]");
    By btnQuanLyHocVien = By.xpath("//div[@class='sidebar-menu--item'][2]");

    CommonFunctions commonFunctions= new CommonFunctions();

    int intTimeOut= Integer.parseInt(System.getProperty("objectTimeout").trim());


    public managementHome(WebDriver driver) {

        if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            this.appiumDriver = (AppiumDriver) driver;
        } else {
            this.driver = driver;
        }
    }
    public void funcShowSidebar() {

        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver,btnSidebar,intTimeOut); //wait for element fromPort loaded ( located, can interact w/ ) in about 60s

//                driver.findElement(btnSidebar).click();

                WebElement button = driver.findElement(btnSidebar);
                ((JavascriptExecutor)driver).executeScript("arguments[0].click();",button);

            }
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    public void funcClickMenuItem(String strMenuName) {
        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver,btnSidebar,intTimeOut);

                By btnMenuItem = By.xpath("//p[text()='" + strMenuName + "'] | //div[text()='" + strMenuName + "']");

                driver.findElement(btnMenuItem).click();

            }

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

}
