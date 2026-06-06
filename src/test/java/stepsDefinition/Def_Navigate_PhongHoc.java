package stepsDefinition;

import common.ContextSteps;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.Ob_Navigate_PhongHoc;
import pageObject.Ob_Yoedu_DangNhap;
import pageObject.blazeDemoSelect;

import java.time.Duration;

public class Def_Navigate_PhongHoc {
        WebDriver driver;
        AppiumDriver appiumDriver;
        WebDriverWait wait;
        Ob_Navigate_PhongHoc Ob_Navigate_PhongHoc;

        public Def_Navigate_PhongHoc() throws Throwable{
            ContextSteps contextSteps = new ContextSteps();
            if (System.getProperty("osName").trim().toLowerCase().contains("windows")
                    || System.getProperty("osName").trim().toLowerCase().contains("mac"))
            {
                driver = contextSteps.getDriver();
                Ob_Navigate_PhongHoc= new Ob_Navigate_PhongHoc(driver);
                wait =  new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
            }

            if (System.getProperty("osName").trim().toLowerCase().contains("android"))
            {
                appiumDriver = (AppiumDriver) contextSteps.getDriver();
                Ob_Navigate_PhongHoc = new Ob_Navigate_PhongHoc(appiumDriver);
                wait =  new WebDriverWait(appiumDriver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
            }
        }

    @Then("Toi den trang Phong Hoc")
    public void toiDenTrangPhongHoc() {
        try{
            System.out.println("I enter Phong Hoc page");
            Ob_Navigate_PhongHoc.funcTionNavigatePhongHoc();

        } catch (Exception e){
            Assert.fail(e.getMessage());
        }
    }
}