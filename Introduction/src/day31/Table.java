package day31;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		WebElement table=driver.findElement(By.xpath("//div[@class='left-align']//table[@id='product']"));
		
		List<WebElement> rows=table.findElements(By.tagName("tr"));
		for(WebElement row:rows) {
			List<WebElement> cols=row.findElements(By.tagName("td"));
			
			for(WebElement col:cols) {
				System.out.println(col.getText());
			}
		}
	}

}
