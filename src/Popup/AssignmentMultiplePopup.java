package Popup;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignmentMultiplePopup {

	public static void main(String[] args) throws InterruptedException , IOException {
		
		String dateTime = LocalDateTime.now().toString().replaceAll(":", "-") ;
		String dynamicName = "DwsSearchBox"+ dateTime ;
		ChromeDriver driver = new ChromeDriver() ;
		
		driver.manage().window().maximize(); 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000) ;
		
		String parentHandle = driver.getWindowHandle();
		System.out.println(parentHandle);
		WebDriverWait wait = new  WebDriverWait(driver, Duration.ofSeconds(15));
		
		Actions act = new Actions(driver);
		
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Facebook']")));
		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		Thread.sleep(2000) ;
		
		driver.findElement(By.xpath("//a[text()='Twitter']")).click();
		Thread.sleep(2000) ;
		
		driver.findElement(By.xpath("//a[text()='YouTube']")).click();
		Thread.sleep(2000) ;
		
		driver.findElement(By.xpath("//a[text()='Google+']")).click();
		Thread.sleep(2000) ;
		
		Set<String> allHandles = driver.getWindowHandles();
		Thread.sleep(1000) ;
		for (String str : allHandles) {
			driver.switchTo().window(str);
			String windowTitle = driver.getTitle();
			
			if (windowTitle.equals("NopCommerce | Facebook")) {
				driver.findElement(By.xpath("//input[contains(@id,'_r_')]")).sendKeys("rakshasancheti11@gmail.com");
				Thread.sleep(3000);
			}
			else if (windowTitle.equals("nopCommerce (@nopCommerce) / X")) {
				driver.findElement(By.xpath("//span [text()='Create account']")).click();
				Thread.sleep(3000);
				driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Raksha") ;
				Thread.sleep(3000);
				driver.findElement(By.xpath("//input[@name='email']")).sendKeys("rakshasancheti11@gmail.com");
				Thread.sleep(3000);
				driver.findElement(By.xpath("//select[@id='SELECTOR_1']")).sendKeys("Aug");
				Thread.sleep(3000);
				driver.findElement(By.xpath("//select[@id='SELECTOR_2']")).sendKeys("12");
				Thread.sleep(3000);
				driver.findElement(By.xpath("//select[@id='SELECTOR_3']")).sendKeys("2003");
				Thread.sleep(3000);
			}
			else if (windowTitle.equals("Google Workspace Update")) {
				driver.findElement(By.xpath("//input[@name='q']")).sendKeys("SouravS Joshi");
				Thread.sleep(3000);
			}
			else if (windowTitle.equals("YouTube")) {
				driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("Sourav Joshi");
				Thread.sleep(3000);
				driver.findElement(By.xpath("//button[@title='Search']")).click();
				Thread.sleep(2000);
			}
			else if (windowTitle.equals("Demo Web Shop")) {
				driver.switchTo().window(parentHandle);
				WebElement icon = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']")) ;
				File from = icon.getScreenshotAs(OutputType.FILE) ;
				File to = new File("C:\\SeleniumFile\\"+dynamicName+".png") ;
				Thread.sleep(2000) ;
				FileHandler.copy(from, to) ;
				
			}
		}
		driver.quit();
	}
}