package Popup;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MultipleChildWindow {
	public static void main(String[] args) throws InterruptedException {
		String expected_url = "https://x.com/nopCommerce";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com");
		Thread.sleep(2000);
		String parentHandle = driver.getWindowHandle();
		System.out.println(parentHandle);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Facebook']")));
		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Twitter']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='YouTube']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Google+']")).click();
		Set<String> allHandles = driver.getWindowHandles();
		Thread.sleep(1000);
		for(String str : allHandles) {
			driver.switchTo().window(str);
			String actual_url = driver.getCurrentUrl();
			if(expected_url.equals(actual_url)) {
				Thread.sleep(1000);
				driver.findElement(By.xpath("//span[text()='Create account'])")).click();
			}
			Thread.sleep(2000);
		}
		
		
	}
	
	

}
