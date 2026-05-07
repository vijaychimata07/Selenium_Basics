package practice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsExecutor {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	Thread.sleep(3000);
	JavascriptExecutor jse= (JavascriptExecutor)driver;
	jse.executeScript("window.scrollBy(0,2000)");
	Thread.sleep(3000);
	jse.executeScript("window.scrollTo(0,0)");
	
}
}
