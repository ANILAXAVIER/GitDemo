package day18;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Carts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		String[] itemsNeeded= {"Cucumber","Brocolli","Beetroot","Beans"};
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		
		int count=0;
		
		List<WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
		
		for(int i=0;i<products.size();i++)
		{
			//Brocolli - 1 kg
			
			String[] name=products.get(i).getText().split("-");
			//name[0]=Brocolli
			//Name[1]=- 1 kg
			
			String formattedName=name[0].trim();
			System.out.println(formattedName);
			
			//convert Array to ArrayList
			
			List itemsNeededList=Arrays.asList(itemsNeeded);
			
			if(itemsNeededList.contains(formattedName))
			{
				count++;
				//driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();//add to cart locator
				
				if(count==4) {
					break;
				}
				
			}
		}
		//driver.close();
		//explicit wait
				
	}

}
