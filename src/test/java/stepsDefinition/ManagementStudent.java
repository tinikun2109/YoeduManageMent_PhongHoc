package stepsDefinition;

import common.CommonFunctions;
import common.ContextSteps;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.managementGrade;
import pageObject.managementStudent;

import java.time.Duration;

public class ManagementStudent {
    WebDriver driver;
    AppiumDriver appiumDriver;
    WebDriverWait wait;
    managementStudent managementStudent;


    CommonFunctions commonFunctions = new CommonFunctions();

    public ManagementStudent() {
        ContextSteps contextSteps = new ContextSteps();
        driver = contextSteps.getDriver();
        managementStudent = new managementStudent(driver);

        if (System.getProperty("osName").trim().toLowerCase().contains("windows")) {
            driver = contextSteps.getDriver();

            managementStudent = new managementStudent(driver);

            wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));

        } else if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            appiumDriver = (AppiumDriver) contextSteps.getDriver();

            managementStudent = new managementStudent(appiumDriver);

            wait = new WebDriverWait(appiumDriver, Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));

        }

    }

    @And("I click the button create new student")
    public void iClickTheButtonCreateNewStudent() {
        try {
            System.out.println("I click the button create new student");
            managementStudent.funcClickCreateNewStudent();

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }


    @Then("I enter student detail with number {string}, name {string}, password {string}, address {string}, email {string}, gender {string}, relationship {string}, diffrent relationship {string}, studentname {string}, studentcode {string},  studentbirthday {string}, studentgender {string},studentPhoneNumber {string}, description {string}, current school {string} , grade {string}, note {string} and status {string} consultant {string}, referrerPhone {string}")
    public void iEnterStudentDetailWithNumberNamePasswordAddressEmailGenderRelationshipDiffrentRelationshipStudentnameStudentcodeStudentbirthdayStudentgenderStudentPhoneNumberDescriptionCurrentSchoolGradeNoteAndStatusConsultantReferrerPhone(
            String ParentNumberPhone, String ParentName, String ParentPassword, String ParentAddress, String ParentEmail, String ParentGender,
            String ParentRelationship, String ParentDiffrentRelationship, String StudentName, String StudentCode, String StudentBirthday, String StudentGender,
            String StudentPhoneNumber, String description, String CurrentSchool, String Grade, String note, String status, String consultant, String referrerPhone) {
        try {
            System.out.println("I enter student detail with dynamic data");
            managementStudent.funcEnterStudentDetailInfo(ParentNumberPhone, ParentName, ParentPassword, ParentAddress, ParentEmail, ParentGender,
                    ParentRelationship, ParentDiffrentRelationship, StudentName, StudentCode, StudentBirthday, StudentGender,
                    StudentPhoneNumber, description, CurrentSchool, Grade, note, status, consultant, referrerPhone);
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @Then("I fill form register with facility {string}, grade {string}, subject {string}")
    public void iFillFormRegisterWithFacilityGrade(
            String facility, String grade, String subject
            ) {
        try {
            System.out.println("I fill form register with dynamic data");
            managementStudent.funcFillFormRegister(facility, grade, subject);
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }

    @And("I click the Save button on create student page")
    public void iClickTheSaveButtonOnCreateStudentPage() {
        try {
            System.out.println("I click the Save button on create student page");
            managementStudent.funcClickSave();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I click View on first student row")
    public void iClickViewOnFirstStudentRow() {
        try {
            System.out.println("I click View on first student row");
            managementStudent.funcClickViewFirstStudent();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I click Delete on first student row")
    public void iClickDeleteOnFirstStudentRow() {
        try {
            System.out.println("I click Delete on first student row");
            managementStudent.funcClickDeleteFirstStudent();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I click Close on delete student popup")
    public void iClickCloseOnDeleteStudentPopup() {
        try {
            System.out.println("I click Close on delete student popup");
            managementStudent.funcClickCloseDeletePopup();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @And("I click Confirm delete on delete student popup")
    public void iClickConfirmDeleteOnDeleteStudentPopup() {
        try {
            System.out.println("I click Confirm delete on delete grade popup");
            managementStudent.funcClickConfirmDeletePopup();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    // Dang ky mon hoc cho hoc sinh
    @And("I click Register on first student row")
    public void iClickRegisterOnFirstStudentRow() {
        try {
            System.out.println("I click register on first student row");
            managementStudent.funcClickRegisterFirstStudent();
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }


}
