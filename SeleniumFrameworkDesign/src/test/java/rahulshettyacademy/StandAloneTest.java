package rahulshettyacademy;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client");
		
		String[] itemsNeeded= {"ADIDAS ORIGINAL","IPHONE 13 PRO"};
		
		//login
		driver.findElement(By.id("userEmail")).sendKeys("anilx@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Anila123@");
		driver.findElement(By.id("login")).click();
		
		List<WebElement> items=driver.findElements(By.cssSelector("div.col-lg-4"));
		System.out.println(items.size());
		
		//List itemsNeededList=Arrays.asList(itemsNeeded);
		
		//for(WebElement item:items) {
		//	String text=driver.findElement(By.cssSelector(".card-body b")).getText();
		//	System.out.println(text);
		//	if(itemsNeededList.contains(text)) {
		//		item.findElement(By.cssSelector("button.btn.w-10.rounded")).click();
		//	}
		//	
		
		
		WebElement prod=items.stream().filter(item->
		item.findElement(By.cssSelector("b")).getText().equals("ADIDAS ORIGINAL")).findFirst().orElse(null);
		
		prod.findElement(By.cssSelector("button.btn.w-10.rounded")).click();
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));	
		
		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
	}
}


