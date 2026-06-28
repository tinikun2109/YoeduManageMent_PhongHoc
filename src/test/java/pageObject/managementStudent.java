package pageObject;

import common.CommonFunctions;
import io.appium.java_client.AppiumDriver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class managementStudent {
    WebDriver driver;
    AppiumDriver appiumDriver;

    CommonFunctions commonFunctions= new CommonFunctions();
    int intTimeOut= Integer.parseInt(System.getProperty("objectTimeout").trim());

    //locator danh sách học sinh
    By btnKhoilop = By.xpath("//div[text()='Học viên']");
    By btnCreateStudent = By.xpath("//h2[@id='tableTitle']/following-sibling::button[1]");

    //locator tạo mới học viên
    By txtParentNumberPhone = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='number'])[1]");
    By txtName = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='text'])[1]");
    By txtPassword = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='password'])");
    By txtAddress = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='text'])[2]");
    By txtEmail = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='text'])[3]");
    By cboGender= By.xpath("(//div[@role='combobox'])[1]");
    By cboRelationship = By.xpath("(//div[@role='combobox'])[2]");
    By cboDifferentRelationship = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='text'])[4]");
    By txtStudentName = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='text'])[5]");
    By txtStudentCode = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='text'])[6]");
    By txtStudentBirthday = By.xpath("//input[@placeholder='DD/MM/YYYY']");
    By cboStudentGender = By.xpath("(//div[@role='combobox'])[3]");
    By txtStudentPhoneNumber = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='number'])[2]");
    By txtDescription = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='text'])[8]");
    By txtCurrentSchool = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='text'])[9]");
    By cboGrade = By.xpath("(//div[@role='combobox'])[4]");
    By txtNote = By.xpath("(//input[contains(@class,'MuiInputBase-input') and @type='text'])[10]");
    By cboStatus = By.xpath("(//div[@role='combobox'])[5]");
    By inputImage = By.xpath("//input[@type='file']");
    By cboconsultant = By.xpath("(//input[@id='combo-box'])[1]");
    By cboreferrerPhone = By.xpath("(//input[@id='combo-box'])[2]");
    By btnSave = By.xpath("//button[text()='Lưu']");
    // Dang ky hoc
    By btnDangKyHoc = By.xpath("//button[text()='Đăng ký học']");
    By cboficility = By.xpath("(//div[@role='combobox'])[1]");
    By cboGradeRegister = By.xpath("(//div[@role='combobox'])[2]");
    By cboSubject = By.xpath("(//div[@role='combobox'])[3]");
    By chooseSubject = By.xpath("(//li[@role='option'])[21]");
    By txtRegisterNote = By.xpath("(//input[@type='text'])");
    By btnRadio = By.xpath("(//input[@type='radio'])[1]");
    By btnLuu = By.xpath("//button[text()='Lưu']");
    By btnGetSubject = By.xpath("//button[text()='Lấy dữ liệu khóa học']");
    //locator xem hoc sinh
    String firstStudent = "";
    By firstStudentRow = By.xpath("(//tbody//tr)[1]");
    By firsStudentCodeLink = By.xpath("(//tbody//tr[1]//td[1])[1]");
    By firstStudentActionButton = By.xpath("(//tbody//tr[1]//td[last()]//div[contains(@class,'pointer')])[1]");
    By menuView = By.xpath("//li[@role='menuitem' and .//span[normalize-space(.)='Xem']]");
    By menuRegister = By.xpath("//li[@role='menuitem' and .//span[normalize-space(.)='Đăng ký']]");
    //locator xóa
    By menuDelete = By.xpath("//li[@role='menuitem' and .//span[normalize-space(.)='Xóa']]");
    By deleteDialog = By.xpath("//div[@role='dialog']");
    By btnCloseDelete = By.xpath("//button[contains(text(),'Đóng')]");
    By btnConfirmDelete = By.xpath("//div[@role='dialog']//button[normalize-space(.)='Xóa' or normalize-space(.)='Xoá']");

    //locator tìm kiếm
    By txtSearch = By.xpath("//input[@placeholder='Tìm kiếm ...']");
    //locator đăng ký



    public managementStudent(WebDriver driver) {

        if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            this.appiumDriver = (AppiumDriver) driver;
        } else {
            this.driver = driver;
        }

    }


    public void funcClickCreateNewStudent() {
        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver,btnCreateStudent,intTimeOut); //wait for element fromPort loaded ( located, can interact w/ ) in about 60s
                driver.findElement(btnCreateStudent).click();

            }
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }




    public void funcEnterStudentDetailInfo(
            String ParentNumberPhone, String ParentName, String ParentPassword, String ParentAddress, String ParentEmail, String ParentGender,
            String ParentRelationship, String ParentDiffrentRelationship, String StudentName, String StudentCode, String StudentBirthday, String StudentGender,
            String StudentPhoneNumber, String description, String CurrentSchool, String Grade, String note, String status, String consultant, String referrerPhone) {
        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver,btnSave,intTimeOut);

                driver.findElement(txtParentNumberPhone).sendKeys(ParentNumberPhone);
                driver.findElement(txtName).sendKeys(ParentName);
                driver.findElement(txtPassword).sendKeys(ParentPassword);
                driver.findElement(txtAddress).sendKeys(ParentAddress);
                driver.findElement(txtEmail).sendKeys(ParentEmail);
                // Gioi tinh phu huynh
                if (ParentGender.equals("Nam")) {
                    driver.findElement(cboGender).click();
                    By optionGender = By.xpath("//li[@role='option' and normalize-space(.)='" + ParentGender + "']");
                    driver.findElement(optionGender).click();
                }
                // Moi quan he voi hoc sinh
                if (ParentRelationship.equals("Cha")) {
                    driver.findElement(cboRelationship).click();
                    By optionRelationship = By.xpath("//li[@role='option' and normalize-space(.)='" + ParentRelationship + "']");
                    driver.findElement(optionRelationship).click();
                }
                // Moi quan he khac
                driver.findElement(cboDifferentRelationship).sendKeys(ParentDiffrentRelationship);
                // thong tin hoc sinh
                driver.findElement(txtStudentName).sendKeys(StudentName);
                driver.findElement(txtStudentCode).sendKeys(StudentCode);
                if (StudentBirthday != null && !StudentBirthday.isEmpty()) {
                    WebElement el = driver.findElement(txtStudentBirthday);
                    Thread.sleep(1000);
                    el.click();
                    Thread.sleep(2000);
                    el.sendKeys(StudentBirthday);
                }

                //driver.findElement(txtStudentBirthday).sendKeys(StudentBirthday);
                // Gioi tinh hoc sinh
                if (StudentGender.equals("Nam")) {
                    driver.findElement(cboStudentGender).click();
                    By optionStudentGender = By.xpath("//li[@role='option' and normalize-space(.)='" + StudentGender + "']");
                    driver.findElement(optionStudentGender).click();
                }
                driver.findElement(txtStudentPhoneNumber).sendKeys(StudentPhoneNumber);
                driver.findElement(txtDescription).sendKeys(description);
                driver.findElement(txtCurrentSchool).sendKeys(CurrentSchool);
                // Khoi lop
                if (Grade.equals("Lớp 10")) {
                    driver.findElement(cboGrade).click();
                    By optionGrade = By.xpath("//li[@role='option' and normalize-space(.)='" + Grade + "']");
                    driver.findElement(optionGrade).click();
                }
                driver.findElement(txtNote).sendKeys(note);

                if (status.equals("Ngưng hoạt động")) {
                    driver.findElement(cboStatus).click();
                    By optionStatus = By.xpath("//li[@role='option' and normalize-space(.)='" + status + "']");
                    driver.findElement(optionStatus).click();
                }
                //hinh anh
                    // Tư vấn viên
                if (consultant.equals("Nguyễn Ngọc Uyên")) {
                    driver.findElement(cboconsultant).click();
                    By optionconsultant = By.xpath("//li[@role='option' and normalize-space(.)='" + consultant + "']");
                    driver.findElement(optionconsultant).click();
                }
                    // Số điện thoại người giới thiệu
                if (referrerPhone.equals("0908030099")) {
                    driver.findElement(cboreferrerPhone).click();
                    By optionreferrerPhone = By.xpath("//li[@role='option' and normalize-space(.)='" + referrerPhone + "']");
                    driver.findElement(optionreferrerPhone).click();
                }

            }

            driver.findElement(btnSave).click();

            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }
    public void funcFillFormRegister(String facility, String grade, String subject) {
        try {
            if(System.getProperty("osName").trim().toLowerCase().contains("windows")){
                commonFunctions.waitUntilElementLocated(driver, btnDangKyHoc, intTimeOut);

                WebElement DangKyHocButton = driver.findElement(btnDangKyHoc);
                ((JavascriptExecutor)driver).executeScript("arguments[0].click();", DangKyHocButton);

                if (facility.equals("Thạch Lam")) {
                    driver.findElement(cboficility).click();
                    By optionfacility = By.xpath("//li[@role='option' and normalize-space(.)='" + facility + "']");
                    driver.findElement(optionfacility).click();
                }
                if (subject.equals("QC Automation Test")) {
                    driver.findElement(cboSubject).click();
                    By optionSubject = By.xpath("//li[@role='option' and normalize-space(.)='" + subject + "']");
                    driver.findElement(optionSubject).click();
                    driver.findElement(cboSubject).click();
                }
                if (grade.equals("Lớp 9")) {
                    driver.findElement(cboGradeRegister).click();
                    By optionGradeRegister = By.xpath("//li[@role='option' and normalize-space(.)='" + grade + "']");
                    driver.findElement(optionGradeRegister).click();
                }
                driver.findElement(btnGetSubject).click();
                driver.findElement(btnRadio).click();

            }
            driver.findElement(btnLuu).click();
            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }
    public void uploadImage(String imagePath) {
        try {
            if (driver != null) {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(intTimeOut));
                wait.until(ExpectedConditions.presenceOfElementLocated(inputImage));
                driver.findElement(inputImage).sendKeys(imagePath);
            } else if (appiumDriver != null) {
                WebDriverWait wait = new WebDriverWait(appiumDriver, Duration.ofSeconds(intTimeOut));
                wait.until(ExpectedConditions.presenceOfElementLocated(inputImage));
                appiumDriver.findElement(inputImage).sendKeys(imagePath);
            }
            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));
        } catch (Exception e) {
            Assert.fail("Không thể upload ảnh: " + e.getMessage());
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


    public void funcClickActionFirstStudent() {
        try {
            commonFunctions.waitUntilElementLocated(driver, firstStudentRow, intTimeOut);

            firstStudent = driver.findElement(firsStudentCodeLink).getText();

            commonFunctions.waitUntilElementLocated(driver, firstStudentActionButton, intTimeOut);

            driver.findElement(firstStudentActionButton).click();

            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }
    // CHỌN HỌC SINH ĐỂ XEM CHI TIẾT
    public void funcClickViewFirstStudent() {
        try {

            funcClickActionFirstStudent();

            commonFunctions.waitUntilElementLocated(driver, menuView, intTimeOut);

            WebElement viewButton = driver.findElement(menuView);
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", viewButton);

            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }
    // chon hoc sinh de ĐĂNG KÝ
    public void funcClickRegisterFirstStudent() {
        try {

            funcClickActionFirstStudent();

            commonFunctions.waitUntilElementLocated(driver, menuRegister, intTimeOut);

            WebElement registerButton = driver.findElement(menuRegister);
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", registerButton);

            Thread.sleep(Integer.parseInt(System.getProperty("timeSleep")));

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }


    public void funcClickDeleteFirstStudent() {
        try {

            funcClickActionFirstStudent();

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
