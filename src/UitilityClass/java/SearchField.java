package UitilityClass.java;

import org.openqa.selenium.By;

public class SearchField extends BaseClass {
	
public static void main(String[] args) throws InterruptedException {		
		precondition();
		Thread.sleep(1000);
		login();
		driver.findElement(By.id("small-searchterms")).sendKeys("SDET");
		driver.findElement(By.cssSelector("input[value='Search']")).click();
		logout();
		Thread.sleep(1000);
		postCondition();
		
		
	}

}
