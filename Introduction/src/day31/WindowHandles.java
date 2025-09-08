package day31;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		driver.findElement(By.cssSelector("a.blinkingText")).click();
		
		Set<String> windows=driver.getWindowHandles(); //parentid,child id
		Iterator<String> it=windows.iterator();//parent id
		String parentid=it.next();
		String childid=it.next();
		
		driver.switchTo().window(childid);
		
		String username=driver.findElement(By.cssSelector("p.im-para.red")).getText().split("at")[1].split(" with")[0].trim();
		
		driver.switchTo().window(parentid);
		
		driver.findElement(By.id("username")).sendKeys(username);
		
	}

}
