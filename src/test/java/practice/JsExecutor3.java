package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsExecutor3 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.google.com");
	WebElement element = driver.findElement(By.name("q"));
	Thread.sleep(3000);
	JavascriptExecutor jse = (JavascriptExecutor) driver;
	jse.executeScript("arguments[0].style.border='10px dotted red'",element);
	jse.executeScript("arguments[0].style.background='yellow'", element);
	jse.executeScript("arguments[0].value='vijay'", element);
	jse.executeScript("arguments[0].style.fontweight='bold'", element);
	jse.executeScript("arguments[0].style.color='blue'", element);
	
}
}
