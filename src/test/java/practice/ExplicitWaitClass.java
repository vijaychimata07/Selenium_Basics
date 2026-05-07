package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitClass {
public static void main(String[] args) {
	WebDriver driver= new ChromeDriver();
	driver.get("https://omayo.blogspot.com/"); 
	driver.manage().window().maximize();
	driver.findElement(By.cssSelector("#timerButton")).click();
//	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#timerButton"))).click();
//	wait.until(ExpectedConditions.alertIsPresent()).accept();
//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#ta1"))).sendKeys("Vijay");
	
}
}
