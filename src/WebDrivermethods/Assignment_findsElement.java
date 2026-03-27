package WebDrivermethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_findsElement {
	
		
		public static void main(String[] args) throws InterruptedException {
			
			String expected_url = "https://demowebshop.tricentis.com/";
				
				ChromeDriver driver = new ChromeDriver();
				
				driver.manage().window().maximize();
				
				driver.get("https://demowebshop.tricentis.com/");
				
				Thread.sleep(1000);
				
				String actual_url = driver.getCurrentUrl();
			
				if(expected_url.equals(actual_url)){
					
					System.out.println("i am in dws homepage and TestCase is pass");		
				}
				
				else {
					System.out.println("i am not in dws homepage and testCase is fail");
				}
				
				List<WebElement> target = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));
//				List<WebElement> target = driver.findElements(By.xpath("//a[@target='_blank']"));

				
				for(WebElement web: target) {
					
					web.click();
//					driver.navigate().back();

				Thread.sleep(2000);
					
				}
				Thread.sleep(2000);
				driver.close();
	}

}
