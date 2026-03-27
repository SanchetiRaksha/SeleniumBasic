package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FooterSection {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Facebook")).click();
		
		driver.findElement(By.linkText("Twitter")).click();
		
		driver.findElement(By.linkText("RSS")).click();
         driver.navigate().back();	
		driver.findElement(By.linkText("YouTube")).click();

		driver.findElement(By.linkText("Google+")).click();
		Thread.sleep(1000);

		driver.close();
		driver.quit();


		
	}

}
