package stepsDefinition;

import common.ContextSteps;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.blazeDemoChoose;

import java.time.Duration;

public class BlazeDemoChoose {
    WebDriver driver;
    AppiumDriver appiumDriver;
    WebDriverWait wait;
    blazeDemoChoose blazeDemoChoose;

    public BlazeDemoChoose() throws Throwable{
        ContextSteps contextSteps = new ContextSteps();
        if (System.getProperty("osName").trim().toLowerCase().contains("windows")
        || System.getProperty("osName").trim().toLowerCase().contains("mac"))
        {
            driver = contextSteps.getDriver();
            blazeDemoChoose = new blazeDemoChoose(driver);
            wait =  new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
        }

        if (System.getProperty("osName").trim().toLowerCase().contains("android"))
        {
            appiumDriver = (AppiumDriver) contextSteps.getDriver();
            blazeDemoChoose = new blazeDemoChoose(appiumDriver);
            wait =  new WebDriverWait(appiumDriver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
        }
    }

    @And("I click Choose This FLight")
    public void iClickChooseThisFLight() {
        try{
            System.out.println("I click Choose This FLight");

            blazeDemoChoose.funcClickButton();

        } catch (Exception e){
            Assert.fail(e.getMessage());
        }
    }
}
