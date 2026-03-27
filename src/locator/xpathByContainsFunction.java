package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

class xpathByContainsFunction {
	
	public static void main(String[] args) throws InterruptedException {
		
     ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		
		Thread.sleep(1000);
		
		driver.quit();	
	}

}
