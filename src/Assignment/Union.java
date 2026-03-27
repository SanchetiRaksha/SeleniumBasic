package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Union {

	public static void main(String[] args) {
		
		
	ChromeDriver driver = new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://www.unionbankofindia.bank.in/");
	
	driver.close();	}
}
