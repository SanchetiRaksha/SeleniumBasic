package Popup;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysByRobot {
	
	public static void main(String[] args) throws InterruptedException, AWTException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Robot bot = new Robot();
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		
		bot.keyPress(KeyEvent.VK_R);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_A);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_K);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_S);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_H);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_A);	
		//Release the words
		bot.keyRelease(KeyEvent.VK_TAB);
		bot.keyRelease(KeyEvent.VK_R);
		bot.keyRelease(KeyEvent.VK_A);
		bot.keyRelease(KeyEvent.VK_K);
		bot.keyRelease(KeyEvent.VK_S);
		bot.keyRelease(KeyEvent.VK_H);
		bot.keyRelease(KeyEvent.VK_A);

	}

}
