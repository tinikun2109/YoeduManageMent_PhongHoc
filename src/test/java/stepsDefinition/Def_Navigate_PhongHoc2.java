package stepsDefinition;

import common.ContextSteps;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.Ob_Navigate_PhongHoc2;
import java.time.Duration;

public class Def_Navigate_PhongHoc2 {
    WebDriver driver;
    AppiumDriver appiumDriver;
    WebDriverWait wait;
    Ob_Navigate_PhongHoc2 Ob_Navigate_PhongHoc2;

    public Def_Navigate_PhongHoc2() throws Throwable{
        ContextSteps contextSteps = new ContextSteps();
        if (System.getProperty("osName").trim().toLowerCase().contains("windows")
                || System.getProperty("osName").trim().toLowerCase().contains("mac"))
        {
            driver = contextSteps.getDriver();
            Ob_Navigate_PhongHoc2= new Ob_Navigate_PhongHoc2(driver);
            wait =  new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
        }

        if (System.getProperty("osName").trim().toLowerCase().contains("android"))
        {
            appiumDriver = (AppiumDriver) contextSteps.getDriver();
            Ob_Navigate_PhongHoc2 = new Ob_Navigate_PhongHoc2(appiumDriver);
            wait =  new WebDriverWait(appiumDriver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
        }
    }
    @Then("Toi chon mui ten dan den trang phong hoc")
    public void toiChonMuiTenDanDenTrangPhongHoc() {
        try{
            System.out.println("I enter navigation Phong Hoc page ");
            Ob_Navigate_PhongHoc2.funcTionNavigatePhongHoc2();

        } catch (Exception e){
            Assert.fail(e.getMessage());
        }
    }
}
