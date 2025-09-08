package day5feb;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calendar {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.path2usa.com/travel-companion/");
		Thread.sleep(4000);
		
		//April14
		driver.findElement(By.id("form-field-travel_comp_date")).click();
		
		while(!driver.findElement(By.cssSelector("[class='flatpickr-calendar animate arrowTop open'] [class='flatpickr-current-month']")).getText().contains("April")) {
			driver.findElement(By.xpath("//span[@class='flatpickr-next-month']")).click();
		}
		List<WebElement> elements=driver.findElements(By.cssSelector(".flatpickr-day "));
		
		for(int i=0;i<elements.size();i++)
		{
			String text=driver.findElements(By.cssSelector(".flatpickr-day ")).get(i).getText();
			if(text.equalsIgnoreCase("14"))
			{
				driver.findElements(By.cssSelector(".flatpickr-day ")).get(i).click();
				break;
			}
		}
	}

}
