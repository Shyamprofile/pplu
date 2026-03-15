package Testngpractice;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Ignore;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.Markup;

import io.github.bonigarcia.wdm.WebDriverManager;

public class practicefinal extends practicefinalbasetest{
//Will take data from dataprovider and execute it 
	@Test( dataProvider= "dp" , dataProviderClass= practicefinalbasetest.class )
	public void k(String username, String password) throws InterruptedException {
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(2));
	    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='username']")));
	    driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
	    driver.findElement(By.name("password")).sendKeys(password);
	    driver.findElement(By.xpath("//button[@type='submit']")).click();
	    test.log(Status.INFO, "loggedin");
	    SoftAssert ass = new SoftAssert();
	    ass.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index","Url not same");
	    Assert.assertEquals(driver.getTitle(), "OrangeHRM" ,"title not same");
	    wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText("Recruitment")));
	    driver.findElement(By.partialLinkText("Recruitment")).click();
//will attach screenshot at log level for extent report	    
	    test.log(Status.PASS, MediaEntityBuilder.createScreenCaptureFromBase64String(takescreenshot()).build());
	    ass.assertAll();
	}
	@Ignore
	@Test
	public void openfacebook() {
		driver.get("https://facebook.com");
	}
	@Test
	public void opengoogle() {
		driver.get("https://google.com");
	}
}
