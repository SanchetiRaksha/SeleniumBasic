package MouseAndKeyboard;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PlaywithActionsclass {

	public static void main(String[] args) throws InterruptedException {
		
//		Sendvalues inside search field and click search button. condn: Don't use any webelement and mousemethods.
		
		ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(3000);

        Actions act = new Actions(driver);
        for(int i=0; i>7; i++)
        {
            act.keyDown(Keys.TAB).perform();

        }
//		Thread.sleep(2000);
//		act.keyDown(Keys.TAB).perform();
//		Thread.sleep(2000);	
//		act.keyDown(Keys.TAB).perform();
//		act.keyDown(Keys.TAB).perform();
//		act.keyDown(Keys.TAB).perform();
//		act.keyDown(Keys.TAB).perform();
		act.sendKeys("Desktop").perform();
		act.keyDown(Keys.TAB).perform();
		act.keyDown(Keys.ENTER).perform();


	}
}
