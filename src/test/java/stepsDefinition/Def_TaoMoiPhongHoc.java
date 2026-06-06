package stepsDefinition;

import common.ContextSteps;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.Ob_TaoMoiPhongHoc;

import java.time.Duration;


public class Def_TaoMoiPhongHoc {
    WebDriver driver;
    AppiumDriver appiumDriver;
    WebDriverWait wait;
    Ob_TaoMoiPhongHoc Ob_TaoMoiPhongHoc;

    public Def_TaoMoiPhongHoc() throws Throwable{
        ContextSteps contextSteps = new ContextSteps();
        if (System.getProperty("osName").trim().toLowerCase().contains("windows")
                || System.getProperty("osName").trim().toLowerCase().contains("mac"))
        {
            driver = contextSteps.getDriver();
            Ob_TaoMoiPhongHoc= new Ob_TaoMoiPhongHoc(driver);
            wait =  new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
        }

        if (System.getProperty("osName").trim().toLowerCase().contains("android"))
        {
            appiumDriver = (AppiumDriver) contextSteps.getDriver();
            Ob_TaoMoiPhongHoc = new Ob_TaoMoiPhongHoc(appiumDriver);
            wait =  new WebDriverWait(appiumDriver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
        }
    }
    @And("Toi tao moi mot phong hoc")
    public void toiTaoMoiMotPhongHoc() {
        try{
            System.out.println("I make new Phong Hoc");
            Ob_TaoMoiPhongHoc.funcTionTaoMoiPhongHoc();

        } catch (Exception e){
            Assert.fail(e.getMessage());
        }
    }
}
