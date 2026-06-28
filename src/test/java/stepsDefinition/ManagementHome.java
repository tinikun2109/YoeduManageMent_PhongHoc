package stepsDefinition;

import common.CommonFunctions;
import common.ContextSteps;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.managementHome;

import java.time.Duration;


public class ManagementHome {

    WebDriver driver;
    AppiumDriver appiumDriver;
    WebDriverWait wait;
    managementHome managementHome;
    CommonFunctions commonFunctions = new CommonFunctions();

    public ManagementHome(){
        ContextSteps contextSteps=new ContextSteps();

        if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
            driver=contextSteps.getDriver();

            managementHome =new managementHome(driver);

            wait=new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));

        }

        else if(System.getProperty("osName").trim().toLowerCase().contains("android")){
            appiumDriver=(AppiumDriver) contextSteps.getDriver();

            managementHome =new managementHome(appiumDriver);

            wait=new WebDriverWait(appiumDriver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));

        }
    }

    @When("I click the menu on the left side")
    public void iShowTheSideBar() {
        try {
            System.out.println("I click the menu on the left side");
            managementHome.funcShowSidebar();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @Then("I click the menu item {string}")
    public void iClickTheMenuItem(String strMenuName) {
        try {
            System.out.println("I click the menu item "+ strMenuName);
            managementHome.funcClickMenuItem(strMenuName);
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }


}
