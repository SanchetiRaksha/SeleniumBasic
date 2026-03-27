package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelctor {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Cake");
		
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		
		Thread.sleep(3000);
		
		driver.close();	
		}

}
