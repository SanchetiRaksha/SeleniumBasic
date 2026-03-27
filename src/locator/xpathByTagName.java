package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathByTagName {
	
	public static void main(String[] args) throws InterruptedException {
		
	     ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demowebshop.tricentis.com/");
			
			driver.findElement(By.xpath("//input")).sendKeys("mobile");
			
			driver.findElement(By.xpath("(//input)[2]")).click();


	}		

}
