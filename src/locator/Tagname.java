package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tagname {
	
	public static void main(String[] args) throws InterruptedException {
		
		//Open the browser
		ChromeDriver driver = new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//enter into webpage
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement searchField = driver.findElement(By.tagName("input"));       //Inspect we used ctrl+shift+i 
		searchField.sendKeys("Shoes");
		Thread.sleep(3000);
		driver.close();
	}

}
