package day20;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(5));
		
		//driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		String[] itemsNeeded= {"iphone X","Samsung Note 8","Nokia Edge"};
		int count=0;
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("password")).sendKeys("learning");
		
		
		
		driver.findElement(By.xpath("//form[@id='login-form']/div[4]/div[1]/label[2]/span[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("okayBtn")).click();
		//driver.switchTo().alert().accept();
		Thread.sleep(2000);
		
		WebElement post=driver.findElement(By.cssSelector("select.form-control"));
		Select options=new Select(post);
		options.selectByIndex(2);
		
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		
		//WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(5));
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Shop Name']")));
		
		List<WebElement> items=driver.findElements(By.cssSelector("div.card-footer"));
		
		List itemsNeededList=Arrays.asList(itemsNeeded);
		
		for(int i=0;i<items.size();i++)
		{
			String item=driver.findElements(By.cssSelector("h4.card-title")).get(i).getText();
			System.out.println(item);
			if(itemsNeededList.contains(item))
			{
				driver.findElements(By.cssSelector("button.btn.btn-info")).get(i).click();
			}
			if(count==itemsNeeded.length)
			{
				break;
			}
		
		}
		
		driver.findElement(By.xpath("//div[@id='navbarResponsive']/ul/li/a")).click();
		
		
		
		
		
		
	}

}
