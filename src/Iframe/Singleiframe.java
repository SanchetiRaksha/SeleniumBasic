package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Singleiframe {
	public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.dream11.com/fantasy-football");
	Thread.sleep(2000);
	//int argument
//	driver.switchTo().frame(0);
	//String argument
//	driver.switchTo().frame("send-sms-iframe");
	//WebElement argument
	WebElement iframe = driver.findElement(By.className("send-sms-iframe"));
	driver.switchTo().frame(iframe);
	Thread.sleep(1000);
	driver.findElement(By.name("regEmail")).sendKeys("8976543556");
}
}
