package pageObject;

import common.CommonFunctions;
import io.appium.java_client.AppiumDriver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class managementGrade {
    WebDriver driver;
    AppiumDriver appiumDriver;

    //locator danh sách khối lớp
    By btnKhoilop = By.xpath("//div[text()='Khối lớp']");
    By btnCreate = By.xpath("//h2[@id='tableTitle']/following-sibling::button");

    //locator tạo mới khối lớp
    By txtGradeCode = By.xpath("//label[normalize-space(.)='Mã khối lớp']/following-sibling::div//input");
    By txtGradeDescription = By.xpath("//label[normalize-space(.)='Diễn giải']/following-sibling::div//input");
    By txtGradeName = By.xpath("//label[.//span[normalize-space(.)='Tên *']]/following-sibling::div//input");
    By cboStatus = By.xpath("//div[@role='combobox']");
    By btnSave = By.xpath("//button[text()='Lưu']");

    //locator xem khối lớp
    String firstGradeCode = "";
    By firstGradeRow = By.xpath("(//tbody//tr)[1]");
    By firstGradeCodeLink = By.xpath("(//tbody//tr[1]//td[1])[1]");
    By firstGradeActionButton = By.xpath("(//tbody//tr[1]//td[last()]//div[contains(@class,'pointer')])[1]");
    By menuView = By.xpath("//li[@role='menuitem' and .//span[normalize-space(.)='Xem']]");

    //locator xóa
    By menuDelete = By.xpath("//li[@role='menuitem' and .//span[normalize-space(.)='Xóa']]");
    By deleteDialog = By.xpath("//div[@role='dialog']");
    By btnCloseDelete = By.xpath("//div[@role='dialog']//button[normalize-space(.)='Đóng' or normalize-space(.)='Đóng']");
    By btnConfirmDelete = By.xpath("//div[@role='dialog']//button[normalize-space(.)='Xóa' or normalize-space(.)='Xoá']");

    //locator tìm kiếm
    By txtSearch = By.xpath("//input[@placeholder='Tìm kiếm ...']");
    CommonFunctions commonFunctions= new CommonFunctions();
    int intTimeOut= Integer.parseInt(System.getProperty("objectTimeout").trim());



    public managementGrade(WebDriver driver) {

        if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            this.appiumDriver = (AppiumDriver) driver;
        } else {
            this.driver = driver;
        }
    }


    public void funcClickCreateNewGrade() {
        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver,btnCreate,intTimeOut); //wait for element fromPort loaded ( located, can interact w/ ) in about 60s
                driver.findElement(btnCreate).click();

            }
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }




    public void funcEnterGradeDetailInfo(String strGradeCode, String strGradeName, String strDescription, String strStatus) {
        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver,btnSave,intTimeOut);

                driver.findElement(txtGradeCode).sendKeys(strGradeCode);
                driver.findElement(txtGradeDescription).sendKeys(strDescription);
                driver.findElement(txtGradeName).sendKeys(strGradeName);

                if (strStatus.equals("Ngưng hoạt động")) {
                    driver.findElement(cboStatus).click();
                    By optionStatus = By.xpath("//li[@role='option' and normalize-space(.)='" + strStatus + "']");
                    driver.findElement(optionStatus).click();
                }
            }

            driver.findElement(btnSave).click();

            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    public void funcClickSave() {
        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver, btnSave, intTimeOut);

                WebElement button = driver.findElement(btnSave);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));
            }
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    public void funcClickActionFirstGrade() {
        try {
            commonFunctions.waitUntilElementLocated(driver, firstGradeRow, intTimeOut);

            firstGradeCode = driver.findElement(firstGradeCodeLink).getText();

            commonFunctions.waitUntilElementLocated(driver, firstGradeActionButton, intTimeOut);

            driver.findElement(firstGradeActionButton).click();

            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    public void funcClickViewFirstGrade() {
        try {

            funcClickActionFirstGrade();

            commonFunctions.waitUntilElementLocated(driver, menuView, intTimeOut);

            WebElement viewButton = driver.findElement(menuView);
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", viewButton);

            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    public void funcClickDeleteFirstGrade() {
        try {

            funcClickActionFirstGrade();

            commonFunctions.waitUntilElementLocated(driver, menuDelete, intTimeOut);

            WebElement deleteButton = driver.findElement(menuDelete);
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", deleteButton);

            commonFunctions.waitUntilElementLocated(driver, deleteDialog, intTimeOut);

            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    public void funcClickCloseDeletePopup() {
        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){

                commonFunctions.waitUntilElementLocated(driver, btnCloseDelete, intTimeOut);

                WebElement closeButton = driver.findElement(btnCloseDelete);
                ((JavascriptExecutor)driver).executeScript("arguments[0].click();", closeButton);

                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));
            }
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    public void funcClickConfirmDeletePopup() {
        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){

                commonFunctions.waitUntilElementLocated(driver, btnConfirmDelete, intTimeOut);

                WebElement deleteButton = driver.findElement(btnConfirmDelete);
                ((JavascriptExecutor)driver).executeScript("arguments[0].click();", deleteButton);

                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));
            }
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }


    public void verifyErrorMessage(String strErrorMessage) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            By errorMessage = By.xpath(
                    "//*[contains(@class,'MuiFormHelperText-root') " +
                            "or contains(@class,'MuiAlert-message') " +
                            "or contains(@class,'MuiSnackbarContent-message')]" +
                            "[contains(normalize-space(.),\"" + strErrorMessage + "\")]"
            );

            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));

            Assert.assertTrue("Expected error message: " + strErrorMessage + " but actual is: " + element.getText().trim(),element.getText().trim().contains(strErrorMessage));
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    public void funcEnterKeywords(String strKeywords) {
        try{
            driver.findElement(txtSearch).sendKeys(strKeywords);

            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }

    public void funcVerifySearchResult(String strKeywords, String strExpectedResult) {
        try {

            By tableRows = By.xpath("//table//tbody/tr");

            List<WebElement> rows = driver.findElements(tableRows);

            if (strExpectedResult.equalsIgnoreCase("HAS_DATA")) {

                Assert.assertFalse("Expected has data, but table is empty", rows.isEmpty());

                for (WebElement row : rows) {
                    String actualRowText = row.getText().toLowerCase();
                    String keyword = strKeywords.toLowerCase();

                    Assert.assertTrue(
                            "Search result is incorrect. Row does not contain keyword: "
                                    + strKeywords + ". Actual row: " + row.getText(),
                            actualRowText.contains(keyword)
                    );
                }

            } else if (strExpectedResult.equalsIgnoreCase("NO_DATA")) {

                Assert.assertTrue("Expected no data, but table still has data", rows.isEmpty());

            } else {
                Assert.fail("Invalid expectedResult: " + strExpectedResult);
            }
        }catch (Exception e){
            Assert.fail(e.getMessage());
        }
    }
}
