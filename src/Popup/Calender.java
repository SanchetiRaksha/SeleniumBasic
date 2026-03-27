package Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender {
	
	public static void  main(String[]arg) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		Thread.sleep(2000);
		//calender with taxtfield
		driver.findElement(By.id("datepicker2")).sendKeys("05/26/2026");
		//Calender With disable TextField
		Thread.sleep(2000);
		driver.findElement(By.className("col-xs-1")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".ui-state-default.ui-state-highlight")).click();
	}

}
