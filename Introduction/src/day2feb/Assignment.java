package day2feb;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		String label=driver.findElement(By.xpath("//*[@id=\"checkbox-example\"]/fieldset/label[2]")).getText();
		driver.findElement(By.id("checkBoxOption2")).click();
		
		Select dd=new Select(driver.findElement(By.id("dropdown-class-example")));
		dd.selectByVisibleText(label);
		
		driver.findElement(By.id("name")).sendKeys(label);
		driver.findElement(By.id("alertbtn")).click();
		
		String message=driver.switchTo().alert().getText().split(",")[0].split(" ")[1].trim();
		System.out.println(message);
		
		if(message==label) {
			driver.switchTo().alert().accept();
		}
		
		System.out.println("Completed");
	}

}
