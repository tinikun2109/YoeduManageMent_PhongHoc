package pageObject;
import common.CommonFunctions;
import io.appium.java_client.AppiumDriver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Ob_TaoMoiPhongHoc {
    WebDriver driver;
    AppiumDriver appiumDriver;

    By MaPH = By.xpath("//*[text()='Mã*']/ancestor::div[1]//input");
    By TenPH = By.xpath("//span[normalize-space()='Mã*']/following::input[1]");
    By DienGiaiPH = By.xpath("//span[normalize-space()='Mã*']/following::input[2]");
    By SLHS = By.xpath("//span[normalize-space()='Mã*']/following::input[3]");
    By CoSo = By.xpath("//span[normalize-space()='Mã*']/following::input[4]");

    By btnDauCong = By.xpath("//*[name()='path' and contains(@d,'M13 7h-2v4')]");
    By btnLuu = By.xpath("//*[name()='path' and contains(@d,'M17 3H5c-1')]");
    CommonFunctions commonFunctions = new CommonFunctions();
    int Timeout = Integer.parseInt(System.getProperty("objectTimeout").trim());

    public Ob_TaoMoiPhongHoc(WebDriver driver) {
        if (System.getProperty("osName").trim().toLowerCase().contains("android")) {
            this.appiumDriver = (AppiumDriver) driver;
        } else {
            this.driver = driver;
        }
    }
    public void funcTionTaoMoiPhongHoc(){
        try{
            if (System.getProperty("osName").trim().toLowerCase().contains("windows")){

                commonFunctions.waitUntilElementLocated(driver, btnDauCong, Timeout);
                driver.findElement(btnDauCong).click();
                Thread.sleep(Integer.parseInt(System.getProperty("timeSleep").trim()));

                driver.findElement(MaPH).sendKeys(System.getProperty("MaPH").trim());
                driver.findElement(TenPH).sendKeys(System.getProperty("TenPH").trim());
                driver.findElement(DienGiaiPH).sendKeys(System.getProperty("DienGiaiPH").trim());
                driver.findElement(SLHS).sendKeys(System.getProperty("SLHS").trim());
                driver.findElement(CoSo).sendKeys(System.getProperty("CoSo").trim());

                driver.findElement(btnLuu).click();
            }

            if (System.getProperty("osName").trim().toLowerCase().contains("android")){

                appiumDriver.findElement(btnDauCong).click();
                appiumDriver.findElement(MaPH).sendKeys(System.getProperty("MaPH").trim());
                appiumDriver.findElement(TenPH).sendKeys(System.getProperty("TenPH").trim());
                appiumDriver.findElement(DienGiaiPH).sendKeys(System.getProperty("DienGiaiPH").trim());
                appiumDriver.findElement(SLHS).sendKeys(System.getProperty("SLHS").trim());
                appiumDriver.findElement(CoSo).sendKeys(System.getProperty("CoSo").trim());

//                appiumDriver.findElement(btnPurchaseFlight).click();
                WebElement button = appiumDriver.findElement(btnLuu);
                ((JavascriptExecutor)appiumDriver).executeScript("arguments[0].click();", button);
            }

        } catch(Exception e){
            Assert.fail(e.getMessage());
        }
    }
}
