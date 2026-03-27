package Basics;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Twitterscrrenshot {
	public static void main(String[] args) throws IOException, InterruptedException {
		String date=LocalDateTime.now().toString().replaceAll(":", "-");
		String dynamicName="vijay"+date;
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://x.com/actorvijay");
		Thread.sleep(7000);
		//webpage ss
		TakesScreenshot ts =(TakesScreenshot)driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to =new File("C:\\SeleniumFile\\"+dynamicName+".png");
		FileHandler.copy(from, to);
		Thread.sleep(3000);
		
		//bg ss
		WebElement backgroundImg= driver.findElement(By.xpath("(//img[@class='css-9pa8cd'])[1]"));
		File from1=backgroundImg.getScreenshotAs(OutputType.FILE);
		File to1=new File("C:\\SeleniumFile\\"+dynamicName+"bg.png");
		FileHandler.copy(from1, to1);
		Thread.sleep(3000);
		
		//profile ss
		WebElement ProfileImg= driver.findElement(By.xpath("(//img[@class='css-9pa8cd'])[2]"));
		File from2=ProfileImg.getScreenshotAs(OutputType.FILE);
		File to2=new File("C:\\SeleniumFile\\"+dynamicName+"pf.png");
		FileHandler.copy(from2, to2);
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
		
		
	}

}