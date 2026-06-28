package stepsDefinition;

import common.CommonFunctions;
import common.ContextSteps;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.managementGrade;


import java.time.Duration;


public class ManagementGrade {

    WebDriver driver;
    AppiumDriver appiumDriver;
    WebDriverWait wait;
    managementGrade managementGrade;

    CommonFunctions commonFunctions = new CommonFunctions();

    public ManagementGrade()  {
        ContextSteps contextSteps=new ContextSteps();

        if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
            driver=contextSteps.getDriver();

            managementGrade=new managementGrade(driver);

            wait=new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));

        }

        else if(System.getProperty("osName").trim().toLowerCase().contains("android")){
            appiumDriver=(AppiumDriver) contextSteps.getDriver();

            managementGrade=new managementGrade(appiumDriver);

            wait=new WebDriverWait(appiumDriver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));

        }

    }


    @And("I click the button create new grade")
    public void iClickTheButtonCreateNewGrade() {
        try {
            System.out.println("I click the button create new grade");
            managementGrade.funcClickCreateNewGrade();

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @Then("I enter grade detail with code {string}, name {string}, description {string} and status {string}")
    public void iEnterGradeDetailWithCodeNameDescriptionAndStatus( String strGradeCode,
                                                                   String strGradeName,
                                                                   String strDescription,
                                                                   String strStatus) {
        try {
            System.out.println("I enter grade detail with dynamic data");
            managementGrade.funcEnterGradeDetailInfo(strGradeCode, strGradeName, strDescription, strStatus);
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I click the Save button on create grade page")
    public void iClickTheSaveButtonOnCreateGradePage() {
        try {
            System.out.println("I click the Save button on create grade page");
            managementGrade.funcClickSave();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I verify error message {string}")
    public void iVerifyErrorMessageIs(String strErrorMessage) {
        try {
            System.out.println("I verify error message");
            managementGrade.verifyErrorMessage(strErrorMessage);
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I click View on first grade row")
    public void iClickViewOnFirstGradeRow() {
        try {
            System.out.println("I click View on first grade row");
            managementGrade.funcClickViewFirstGrade();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I click Delete on first grade row")
    public void iClickDeleteOnFirstGradeRow() {
        try {
            System.out.println("I click Delete on first grade row");
            managementGrade.funcClickDeleteFirstGrade();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I click Close on delete grade popup")
    public void iClickCloseOnDeleteGradePopup() {
        try {
            System.out.println("I click Close on delete grade popup");
            managementGrade.funcClickCloseDeletePopup();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I click Confirm delete on delete grade popup")
    public void iClickConfirmDeleteOnDeleteGradePopup() {
        try {
            System.out.println("I click Confirm delete on delete grade popup");
            managementGrade.funcClickConfirmDeletePopup();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I enter keywords {string} in the search bar")
    public void iEnterKeywordsInTheSearchBar(String strKeywords) {
        try {
            System.out.println("I enter keywords "+strKeywords+" in the search bar");
            managementGrade.funcEnterKeywords(strKeywords);
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }


    @And("I verify search result with keywords {string} is {string}")
    public void iVerifySearchResultWithKeywordsIs(String strKeywords, String strExpectedResult) {
        try {
            System.out.println("I verify search result is ");
            managementGrade.funcVerifySearchResult(strKeywords,strExpectedResult);
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }
}
