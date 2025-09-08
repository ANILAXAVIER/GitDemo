package day17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.name("name")).sendKeys("Anila");
		
		driver.findElement(By.name("email")).sendKeys("a@gmail.com");
		
		driver.findElement(By.cssSelector("input[id='exampleInputPassword1']")).sendKeys("Infy");
		
		System.out.println(driver.findElement(By.xpath("//input[@id='exampleCheck1']")).isSelected());
		
		driver.findElement(By.xpath("//input[@id='exampleCheck1']")).click();
		System.out.println(driver.findElement(By.xpath("//input[@id='exampleCheck1']")).isSelected());
		
		Select gender=new Select(driver.findElement(By.id("exampleFormControlSelect1")));
		gender.selectByIndex(1);
		
		driver.findElement(By.id("inlineRadio1")).click();
		driver.findElement(By.xpath("//input[@name='bday']")).sendKeys("09-06-1997");
		
		driver.findElement(By.cssSelector("input[value='Submit']")).click();
		
		
		System.out.println(driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText());
		//String actual=driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText();
//Assert.assertEquals(actual,"Success! The Form has been submitted successfully!.");
		
		
		driver.close();
		
		

	}

}
