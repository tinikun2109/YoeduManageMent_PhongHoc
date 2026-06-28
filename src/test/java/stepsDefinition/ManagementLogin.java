package stepsDefinition;

import common.CommonFunctions;
import common.ContextSteps;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.managementLogin;

import java.time.Duration;

public class ManagementLogin {


    WebDriver driver;
    AppiumDriver appiumDriver;
    WebDriverWait wait;
    managementLogin managementLogin;
    CommonFunctions commonFunctions = new CommonFunctions();

    public ManagementLogin()  {
        ContextSteps contextSteps=new ContextSteps();

        if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
            driver=contextSteps.getDriver();

            managementLogin =new managementLogin(driver);

            wait=new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));

        }

        else if(System.getProperty("osName").trim().toLowerCase().contains("android")){
            appiumDriver=(AppiumDriver) contextSteps.getDriver();

            managementLogin =new managementLogin(appiumDriver);

            wait=new WebDriverWait(appiumDriver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));

        }

    }

    @Given("I open the management education web page")
    public void iOpenTheManagementEducationWebPage() {
        try {
            System.out.println("I open the management education web page");

            commonFunctions.funcReadPropertiesFile("src/main/resources/data.properties");
            commonFunctions.funcReadPropertiesFile("src/main/resources/errorMessage.properties");

            String baseURL = System.getProperty("webUrl");

            if (driver == null) {
                ContextSteps contextSteps = new ContextSteps();
                driver = contextSteps.getDriver();
            }

            // Open URL
            driver.get(baseURL);

            wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));

        } catch (Exception ex) {
            Assert.fail(ex.getMessage());
        }
    }

    @Then("I login with {string} and {string}")
    public void iLoginWithAnd(String user, String pass) {
        try {
            System.out.println("I login with username: "+user+"and password: "+pass);
            managementLogin.funcEnterInformation();

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }


}
