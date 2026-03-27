package Syncronization;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Omayo {

    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://omayo.blogspot.com/");
        WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
        driver.findElement(By.className("dropbtn")).click();
        driver.findElement(By.xpath("//a[text()='Gmail']")).click();
        driver.navigate().back();
        WebElement timerButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("timerButton"))); 
        driver.findElement(By.id("timerButton")).click();
        Alert alt = driver.switchTo().alert();
        System.out.println(alt.getText());
        alt.accept();
        driver.close();
    }
}
