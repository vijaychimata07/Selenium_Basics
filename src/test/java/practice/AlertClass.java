package practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertClass {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://omayo.blogspot.com/");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("#alert1")).click();
	Thread.sleep(2000);
	driver.switchTo().alert().accept();
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("#ta1")).sendKeys("vijay");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("#prompt")).click();
	Thread.sleep(2000);
	Alert alert = driver.switchTo().alert();
	alert.sendKeys("vijay");
	Thread.sleep(2000);
	alert.accept();
}
}
