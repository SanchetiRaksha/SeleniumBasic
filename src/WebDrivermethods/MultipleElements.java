package WebDrivermethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
//		List<WebElement> poll = driver.findElements(By.name("pollanswers-1"));                           //First way
		List<WebElement> poll = driver.findElements(By.xpath("//ul[@class='poll-options']/li/input"));    //Second way
		
		for(WebElement web: poll) {
			
			web.click();
			Thread.sleep(2000);
			
		}
		Thread.sleep(2000);
		driver.close();
	}

}
