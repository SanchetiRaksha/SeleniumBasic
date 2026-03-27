package UitilityClass.java;

import org.openqa.selenium.By;

public class CheckShopping  extends Shopping_Baseclass {

public static void main(String[] args) throws InterruptedException {
			precondition();
			Thread.sleep(1000);
			login();
			driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
			logout();
			Thread.sleep(1000);
			postCondition();		
		}
	}


