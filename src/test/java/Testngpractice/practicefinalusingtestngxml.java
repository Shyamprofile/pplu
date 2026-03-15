package Testngpractice;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Ignore;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import io.github.bonigarcia.wdm.WebDriverManager;

public class practicefinalusingtestngxml extends practicefinalbasetest {
//Will take data from dataprovider and execute it using testngxml
	@Parameters("browser")
	@Test( dataProvider= "dp" , dataProviderClass= practicefinalbasetest.class, groups={"smoke"} )
	public void k(String username, String password) throws InterruptedException, WebDriverException, IOException {
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(2));
	    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='username']")));
	    driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
	    driver.findElement(By.name("password")).sendKeys(password);
	    driver.findElement(By.xpath("//button[@type='submit']")).click();
	    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[@class='oxd-text oxd-text--p orangehrm-attendance-card-state']")));
	    test.log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromPath(takescreenshotasFile(), "hi").build());
	    driver.findElement(By.partialLinkText("Recruitment")).click(); 
	    SoftAssert ass = new SoftAssert();
	    ass.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index","Url not same");
	    Assert.assertEquals(driver.getTitle(), "OrangeHRM" ,"title not same");
	    ass.assertAll();
	    Thread.sleep(10000);
	}
	@Test(groups={"sanity"})
	public void launchgoogle(ITestContext context) {
		driver.get("https://google.com");
	}
}
