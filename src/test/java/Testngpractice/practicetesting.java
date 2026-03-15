package Testngpractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.reactivex.rxjava3.exceptions.Exceptions;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalTime;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

import javax.net.ssl.HttpsURLConnection;

import org.apache.commons.io.FileUtils;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.joda.time.DateTime;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.DataProvider;

import com.sun.org.apache.xerces.internal.impl.dv.util.Base64;


public class practicetesting {

	@Test
	//(dataProvider = "dataprovider" ,expectedExceptions= {org.openqa.selenium.NoSuchElementException.class })
		public void login() {
		WebDriverManager.chromedriver().setup();
		Map<String, Object> pref= new HashMap();
		pref.put("plugins.always_open_pdf_externally", true);
		pref.put("download.default_directory", "D:\\uploads");
		ChromeOptions opt= new ChromeOptions();
		opt.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		opt.setExperimentalOption("prefs", pref);
		opt.addArguments("start-maximized");
		WebDriver driver = new ChromeDriver(opt);
		driver.get("https://practice.expandtesting.com/drag-and-drop-circles");
		WebElement e= driver.findElement(By.xpath("//div[@class='red']"));
		WebElement f= driver.findElement(By.xpath("//div[@id='target']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='red']")));
		Actions act = new Actions(driver);
		act.dragAndDrop(e, f).build().perform();
		
	}
	@DataProvider(parallel=true , indices={1})
	public String[][] dataprovider() throws IOException {
		File file= new File("D:\\uploads\\orghrmlogin.xlsx");
		
		FileInputStream fis= new FileInputStream(file);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet = wb.getSheet("logindata");
		String datas[][]= new String[sheet.getPhysicalNumberOfRows()][sheet.getRow(sheet.getLastRowNum()).getLastCellNum()];
		DataFormatter dft =new DataFormatter(); 
		for(int i =0; i<sheet.getPhysicalNumberOfRows();i++) {
			for(int j =0; j<sheet.getRow(i).getLastCellNum();j++) {
//				System.out.println(sheet.getRow(i).getLastCellNum());
				System.out.print(sheet.getRow(i).getCell(j).getStringCellValue());
				datas[i][j]=sheet.getRow(i).getCell(j).getStringCellValue();
			}
			System.out.println();
		}
		return datas;		
	}
	}
