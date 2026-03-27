package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automationiframe {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
		Thread.sleep(2000);
		//int argument
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("Raksha");
		driver.switchTo().parentFrame();
		driver.findElement(By.xpath("//a[text()='Home']")).click();
		
		
	}

}
