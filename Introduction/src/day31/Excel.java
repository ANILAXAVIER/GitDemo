package day31;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Excel {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(5));
		
		//driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		String filePath="D:\\exceltest.xlsx";
		
		FileInputStream fileStream=new FileInputStream(filePath);
		//FileOutputStream fo=new FileOutputStream(filePath);
		XSSFWorkbook workbook=new XSSFWorkbook(fileStream);
		
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		
		int rowcount=sheet.getLastRowNum()-sheet.getFirstRowNum();
		
		for(int i=1;i<=rowcount;i++) {
			driver.get("https://rahulshettyacademy.com/loginpagePractise/");
			driver.findElement(By.id("username")).sendKeys(sheet.getRow(i).getCell(0).getStringCellValue());
			driver.findElement(By.id("password")).sendKeys(sheet.getRow(i).getCell(1).getStringCellValue());
			driver.findElement(By.xpath("//div/label[2]/input[1]")).click();
			w.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
			driver.findElement(By.id("okayBtn")).click();
			
			w.until(ExpectedConditions.visibilityOfElementLocated(By.className("form-control")));
			Select user=new Select(driver.findElement(By.cssSelector("select.form-control")));
			user.selectByIndex(2);
			
			driver.findElement(By.id("terms")).click();
			driver.findElement(By.id("signInBtn")).click();
			//driver.findElement(By.id("username")).clear();
			
			Thread.sleep(5000);
			
			//String shopName=driver.findElement(By.cssSelector("h1.my-4")).getText();
			Row newRow=sheet.getRow(i);
			
			newRow.createCell(2).setCellValue("success");
		}
			FileOutputStream fo=new FileOutputStream(filePath);
			workbook.write(fo);
			
			}
		
		
		//workbook.close();
		
		//workbook.close();
		
		

	}

