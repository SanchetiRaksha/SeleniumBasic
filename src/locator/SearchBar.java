package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchBar {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement searchField = driver.findElement(By.tagName("input"));        
		searchField.sendKeys("Shoes");
		
		driver.findElement(By.className("button-1")).click();

		Thread.sleep(3000);
		driver.close();
	

	}

}
