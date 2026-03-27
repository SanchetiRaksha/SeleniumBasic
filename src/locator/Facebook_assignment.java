package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook_assignment {
	
	public static void main(String[] args)  throws InterruptedException{
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.linkText("Create new account")).click();
		
		
		driver.findElement(By.name("firstname")).sendKeys("Raksha");
		Thread.sleep(1000);

		
		driver.findElement(By.name("lastname")).sendKeys("Sancheti");
		Thread.sleep(1000);

		
		driver.findElement(By.name("birthday_day")).sendKeys("12");
		Thread.sleep(1000);

		
		driver.findElement(By.name("birthday_month")).sendKeys("Aug");
		Thread.sleep(1000);

		
		driver.findElement(By.name("birthday_year")).sendKeys("2003");
		Thread.sleep(1000);

		
		driver.findElement(By.name("sex")).click();
		Thread.sleep(1000);

		
		driver.findElement(By.name("reg_email__")).sendKeys("9130242225");
		Thread.sleep(1000);

		
		driver.findElement(By.name("reg_passwd__")).sendKeys("123@Ra");
		Thread.sleep(1000);

		
        driver.findElement(By.className("_6j mvm _6wk _6wl _58mi _6o _6v")).click();
		
		driver.close();

}
}
