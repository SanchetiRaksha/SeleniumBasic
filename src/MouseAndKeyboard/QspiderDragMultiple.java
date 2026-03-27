package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class QspiderDragMultiple {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToMultiple?sublist=3");
        Thread.sleep(2000);

        Actions act = new Actions(driver);

        // Drag elements
        WebElement laptopCharger = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
        WebElement mobileCover   = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
        WebElement laptopCover   = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
        WebElement mobileCharger = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
        Thread.sleep(1000);

        WebElement mobileAccessories = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
        WebElement laptopAccessories = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
        Thread.sleep(1000);
        act.moveToElement(mobileCharger).click().perform();
        Thread.sleep(1000);
        act.keyDown(Keys.CONTROL).moveToElement(mobileCover).click().perform();
        Thread.sleep(1000);
        act.dragAndDrop(mobileCharger, mobileAccessories).perform();
        act.moveToElement(laptopCharger).click().perform();
        Thread.sleep(1000);
        act.keyDown(Keys.CONTROL).moveToElement(laptopCover).click().perform();
        Thread.sleep(1000);
        act.dragAndDrop(laptopCharger, laptopAccessories).perform();


    }
}
