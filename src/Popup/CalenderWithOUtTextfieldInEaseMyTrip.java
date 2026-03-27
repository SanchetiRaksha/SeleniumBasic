package Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderWithOUtTextfieldInEaseMyTrip {
	
public static void  main(String[]arg) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.id("ddate")).click();
		driver.findElement(By.id("fst_0_01/02/2026")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("rtag")).click();
		driver.findElement(By.id("snd_6_14/02/2026")).click();	
	}

}
