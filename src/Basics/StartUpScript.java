package Basics;

import org.openqa.selenium.chrome.ChromeDriver;

public class StartUpScript {
	
	public static void main(String[] args) throws InterruptedException{
		
		for(int i=0; i<=5;i++) {
		
		//open the browser
		ChromeDriver driver = new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//waiting condition
		Thread.sleep(2000);
		
		//enter into DemoWebshop
		driver.get("https://demowebshop.tricentis.com/");
		
	//close the browser~
		driver.close();
	}

}
}
