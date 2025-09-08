package day30;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		String[] itemsNeeded= {"iphone X","Samsung Note 8","Nokia Edge","Blackberry"};
		
		WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(5));
		
		
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("password")).sendKeys("learning");
		
		driver.findElement(By.xpath("//div/label[2]/input[1]")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
		driver.findElement(By.id("okayBtn")).click();
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.className("form-control")));
		Select user=new Select(driver.findElement(By.cssSelector("select.form-control")));
		user.selectByIndex(2);
		
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.my-4")));
		
		List<WebElement> phones=driver.findElements(By.cssSelector("div.card-footer"));
		List itemsNeededList=Arrays.asList(itemsNeeded);
		for(int i=0;i<phones.size();i++) {
			String item=driver.findElements(By.xpath("//h4/a")).get(i).getText();
			if(itemsNeededList.contains(item)) {
				driver.findElements(By.cssSelector("button.btn.btn-info")).get(i).click();
			}
		}
		
		driver.findElement(By.cssSelector("a.nav-link.btn.btn-primary")).click();
		driver.findElement(By.cssSelector("button.btn.btn-success")).click();
		
		
		
	}

}
