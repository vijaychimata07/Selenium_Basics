package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsExecutor2 {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	JavascriptExecutor jse = (JavascriptExecutor)driver;
	WebElement element = driver.findElement(By.xpath("(//a[text()='Home'])[3]"));
	jse.executeScript("arguments[0].scrollIntoView(true)", element);
	jse.executeScript("arguments[0].click()", element);
}
}
