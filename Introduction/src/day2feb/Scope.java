package day2feb;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//count of links
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		
		WebElement footerdriver=driver.findElement(By.id("gf-BIG"));
		//count links in footer section
		List<WebElement> footerlinks=footerdriver.findElements(By.tagName("a"));
		System.out.println(footerlinks.size());
		
		//count of links in first column of footer
		WebElement coldriver=footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		
		List<WebElement> collinks=coldriver.findElements(By.tagName("a"));
		System.out.println(collinks.size());
		
		//click on the each of links and check if page is opening
		
		for(int i=1;i<collinks.size();i++) {
			//open each link in new tab
			String clickonlinkTab=Keys.chord(Keys.CONTROL,Keys.ENTER);
			
			coldriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinkTab);
			Thread.sleep(5000);
			
		}
			Set<String> handles=driver.getWindowHandles();
			Iterator<String> it=handles.iterator();
			
			while(it.hasNext()) {
				
				driver.switchTo().window(it.next());
				System.out.println(driver.getTitle());
			}
		}
		
		
		
		
		
		
		
		
		

	}


