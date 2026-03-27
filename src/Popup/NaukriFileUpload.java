package Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NaukriFileUpload {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/registration/createAccount?");
		Thread.sleep(2000);
		driver.findElement(By.id("name")).sendKeys("Raksha Vijykumar Sancheti");
		driver.findElement(By.id("email")).sendKeys("rajshreesancheti09@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Raksha@11");
		Thread.sleep(2000);
		driver.findElement(By.id("mobile")).sendKeys("9130242225");
		driver.findElement(By.xpath("//div[@data-val='exp']")).click();
		Thread.sleep(2000);
		WebElement sendWordFile = driver.findElement(By.xpath("//input[@type='file']"));
		sendWordFile.sendKeys("C:\\SeleniumBatch\\Raksha_Sancheti_QA.docx");
		driver.findElement(By.cssSelector(".chk-label")).click();
		
	}

}
