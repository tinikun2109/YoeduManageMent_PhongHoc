package stepsDefinition;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import common.ContextSteps;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.Ob_Yoedu_DangNhap;


import java.time.Duration;


public class Def_Yoedu_DangNhap {
    WebDriver driver;
    AppiumDriver appiumDriver;
    WebDriverWait wait;
    Ob_Yoedu_DangNhap Ob_Yoedu_DangNhap;

    public Def_Yoedu_DangNhap() throws Throwable{
        ContextSteps contextSteps = new ContextSteps();
        if (System.getProperty("osName").trim().toLowerCase().contains("windows")
                || System.getProperty("osName").trim().toLowerCase().contains("mac"))
        {
            driver = contextSteps.getDriver();
            Ob_Yoedu_DangNhap = new Ob_Yoedu_DangNhap(driver);
            wait =  new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
        }

        if (System.getProperty("osName").trim().toLowerCase().contains("android"))
        {
            appiumDriver = (AppiumDriver) contextSteps.getDriver();
            Ob_Yoedu_DangNhap = new Ob_Yoedu_DangNhap(appiumDriver);
            wait =  new WebDriverWait(appiumDriver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
        }
    }

    @Then("Toi Dang Nhap Voi Account Admin")
    public void toiDangNhapVoiAccountAdmin() {
        try{
            System.out.println("I enter detail information");

            Ob_Yoedu_DangNhap.funcEnterInfomation();

        } catch (Exception e){
            Assert.fail(e.getMessage());
        }
    }
}