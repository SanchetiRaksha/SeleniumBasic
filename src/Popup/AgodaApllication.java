package Popup;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AgodaApllication {
	public static void main(String[] args) throws InterruptedException {

		LocalDate date = LocalDate.now() ;
	    System.out.println(date);
	    
	    LocalDate plusDate = date.plusDays(99) ;
	    System.out.println(plusDate);
	    
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd") ;
		System.out.println("--------------------------------------------------");
		
		String today = formatter.format(date) ;
		String afterDate = formatter.format(plusDate) ;
		
		
		ChromeDriver driver = new ChromeDriver() ;
		
		driver.manage().window().maximize();
		
		driver.get("https://www.agoda.com/en-in/");
		Thread.sleep(1000) ;
		
		driver.findElement(By.cssSelector(".ficon.IconBox__icon.ficon-20.ficon-check-in")).click() ;
		Thread.sleep(1000) ;
		
		driver.findElement(By.xpath("//button[@aria-label='Previous Month']")).click() ;
		Thread.sleep(1000) ;
		driver.findElement(By.xpath("//span[contains(@data-selenium-date,'"+today+"')]")).click() ;
		
       for (; ; ) {
			
			try {
				driver.findElement(By.xpath("//span[contains(@data-selenium-date,'"+afterDate+"')]")).click() ;
				break ;
				
			} catch (Exception e) {
				
				driver.findElement(By.xpath("//button[@aria-label='Next Month']")).click() ;
				
			}
			Thread.sleep(1000) ;
		}
		driver.close() ;
	}
}