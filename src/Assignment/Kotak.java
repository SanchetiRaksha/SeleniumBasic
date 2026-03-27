package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Kotak {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		
		driver.get("https://www.kotak.bank.in/");
		
		driver.close();
	}
}