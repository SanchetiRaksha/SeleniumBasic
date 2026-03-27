package Popup;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalenderAfterDays {
	public static void main(String[] args) throws InterruptedException {
		LocalDate date = LocalDate.now();
		System.out.println(date);
		LocalDate plusDate = date.plusDays(120);
		System.out.println(plusDate);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		System.out.println("==========================================");
		
		String today = formatter.format(date);
		String afterDate = formatter.format(plusDate);
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notiofications");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		//calender with textfield
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='9 Feb 2026']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[contains(@id, '"+today+"')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='10 Feb 2026']")).click();
		for(; ;) {
			try {
				driver.findElement(By.xpath("//li[contains(@id, '"+afterDate+"')]")).click();
				break;
			} catch(Exception e) {
				
			driver.findElement(By.id("img2Nex")).click();		
		}
		Thread.sleep(2000);
		
		}
		}

}
