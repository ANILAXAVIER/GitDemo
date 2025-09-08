import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumIntroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Invoking browser
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Downloads\\chromedriver-win64\\chromedriver-win64");
		driver.get("https://rahulshettyacademy.com/");
		
		String title=driver.getTitle();
		System.out.println("The title is:"+title);
		
		System.out.println(driver.getCurrentUrl());
		driver.close();
		
		System.out.println(driver.getPageSource());
		
		

	}

}
