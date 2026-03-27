package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args)  throws InterruptedException{
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		WebElement login = driver.findElement(By.className("ico-login"));
		
		login.click();

		WebElement cart = driver.findElement(By.className("ico-cart"));
		
		cart.click();
		
		WebElement wishlist = driver.findElement(By.className("ico-wishlist"));
		
		wishlist.click();	
		
		Thread.sleep(3000);
		
		driver.close();		
	}
}
