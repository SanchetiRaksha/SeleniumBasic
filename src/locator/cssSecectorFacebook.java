package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssSecectorFacebook {
	
	public static void main(String[] args) throws InterruptedException {
		
ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.cssSelector("a[data-testid='open-registration-form-button']")).click();
		
		
		driver.findElement(By.cssSelector("input[name=\'firstname\']")).sendKeys("Raksha");
		Thread.sleep(1000);

		driver.findElement(By.cssSelector("input[name='lastname']")).sendKeys("Sancheti");
		Thread.sleep(1000);

		driver.findElement(By.cssSelector("select[name='birthday_day']")).sendKeys("12");
		Thread.sleep(1000);

		driver.findElement(By.cssSelector("select[name='birthday_month']")).sendKeys("Aug");
		Thread.sleep(1000);
	
		driver.findElement(By.cssSelector("select[name='birthday_year']")).sendKeys("2003");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("input[value='1']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("input[name='reg_email__']")).sendKeys("rakshasancheti03@gmail.com");
		Thread.sleep(1000);
	
		driver.findElement(By.cssSelector("input[name='reg_passwd__']")).sendKeys("Raksha@123");
		Thread.sleep(1000);
	
		driver.findElement(By.cssSelector("button[name='websubmit']")).click();
		
		Thread.sleep(1000);

		driver.close();
		
	
	}

}
