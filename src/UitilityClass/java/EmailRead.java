package UitilityClass.java;

import org.openqa.selenium.By;

public class EmailRead extends Emaildetail_Baseclass {
	
	public static void main(String[] args) throws InterruptedException {
		
		precondition();
		Thread.sleep(1000);
		login();
		driver.findElement(By.linkText("rakshasancheti03@gmail.com")).click();
		logout();
		Thread.sleep(1000);
		postCondition();		
	}

}
