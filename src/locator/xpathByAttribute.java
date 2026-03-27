package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathByAttribute {
	
	public static void main(String[] args) throws InterruptedException{
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.xpath("//span[@class='cart-label']")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[@class='cart-label'])[2]")).click();
		
		Thread.sleep(1000);
		
		driver.close();
	}

}
