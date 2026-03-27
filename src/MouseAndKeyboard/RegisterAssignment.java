package MouseAndKeyboard;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RegisterAssignment {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(3000);

        Actions act = new Actions(driver);

     // give focus
     act.click().perform();

     // reach Register
    
     act.sendKeys(Keys.TAB).perform();
     act.sendKeys(Keys.TAB).perform();
     act.sendKeys(Keys.ENTER).perform();

     // fill form
     act.sendKeys(Keys.TAB).sendKeys(Keys.SPACE).perform();
     act.sendKeys(Keys.TAB).sendKeys("Raksha").perform();
     act.sendKeys(Keys.TAB).sendKeys("Sancheti").perform();
     act.sendKeys(Keys.TAB).sendKeys("raksha123@gmail.com").perform();
     act.sendKeys(Keys.TAB).sendKeys("Test@123").perform();
     act.sendKeys(Keys.TAB).sendKeys("Test@123").perform();
     act.sendKeys(Keys.TAB).sendKeys(Keys.ENTER).perform();
    }
}
