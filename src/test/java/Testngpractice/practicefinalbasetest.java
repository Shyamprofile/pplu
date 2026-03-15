package Testngpractice;

import java.awt.Desktop;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Time;
import java.time.Duration;
import java.time.LocalTime;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class practicefinalbasetest {
	ExtentSparkReporter sparkreporter;
	ExtentReports reporter;
	ExtentTest test;
	String d;
	
	WebDriver driver;
	@BeforeSuite(alwaysRun=true)
	@Parameters("browser")
	public void intializebrowser(@Optional("chrome") String browser) {
		switch (browser.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			ChromeOptions option = new ChromeOptions();
			option.addArguments("--start-maximized");
			driver = new ChromeDriver(option);
			break;
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			FirefoxOptions options = new FirefoxOptions();
			options.addArguments("maximized");
			driver = new FirefoxDriver(options);
			break;
		case "edge":
			WebDriverManager.edgedriver().setup();
			EdgeOptions Option = new EdgeOptions();
			Option.addArguments("--start-maximized");
			driver = new EdgeDriver(Option);
			break;
		}
		sparkreporter = new ExtentSparkReporter(new File ("D:\\extentreport/name.html"));
		reporter= new ExtentReports();
		reporter.attachReporter(sparkreporter);
	}
//takes Screenshot as String	
	public String takescreenshot() {
		TakesScreenshot ts =(TakesScreenshot)driver;
		d=ts.getScreenshotAs(OutputType.BASE64);
		return d;
		
	}
//Takes screenshot as file and returns path	
	public String takescreenshotasFile() throws WebDriverException, IOException {
		LocalTime tso= LocalTime.now();
		String s= tso.toString();
		String fd= "D:\\extentreport/s.html";
		File file= new File(fd);
		TakesScreenshot ts =(TakesScreenshot)driver;
		FileUtils.copyFile(ts.getScreenshotAs(OutputType.FILE), file);
		return file.getAbsolutePath();
		
	}
//will create extent test	
	@BeforeMethod
	public void createtest(ITestResult result) {
		test=reporter.createTest(result.getMethod().getMethodName());
	}
//will perform action as  per test case   result	
	@AfterMethod
	public void reporter(ITestResult result) {
		String sd = takescreenshot();
		
		if(result.getStatus()==ITestResult.SUCCESS) {
			System.out.println(result.getStatus() + "uu"+ITestResult.SUCCESS);
			test.pass("passed");
			test.addScreenCaptureFromBase64String(sd);
			test.log(Status.PASS,MediaEntityBuilder.createScreenCaptureFromBase64String(sd).build());
		}
		if(result.getStatus()==ITestResult.FAILURE) {
			System.out.println(result.getStatus() + "uu"+ITestResult.FAILURE);
			test.fail(result.getThrowable());
		}
	}
// flush extent report and open it	
	@AfterSuite
	public void flush() throws IOException {
		reporter.flush();
		Desktop.getDesktop().browse(new File ("D:\\extentreport/name.html").toURI());	
	}

//Dataprovider
	@DataProvider(name="dp" ,parallel= true)
	public String[][] dataprovider() throws IOException {
		File file= new File("D:\\jsondata/orghrmtesting.xlsx");
		FileInputStream fis = new FileInputStream(file);
		XSSFWorkbook workbook= new XSSFWorkbook(fis);
		XSSFSheet sheet= workbook.getSheet("Data");
		int row= sheet.getPhysicalNumberOfRows();
		String dataprovider[][]= new String[row-1][sheet.getRow(row-1).getLastCellNum()];
		for(int i=1;i<= row-1; i++) {
			for(int j=0;j<=sheet.getRow(i).getLastCellNum()-1;j++) {
				
				dataprovider[i-1][j]=sheet.getRow(i).getCell(j).getStringCellValue();
				System.out.println(i +"nnn"+ j);
				System.out.println(dataprovider[i-1][j]);			
			}		
		}
		return dataprovider;
		
	}

}
