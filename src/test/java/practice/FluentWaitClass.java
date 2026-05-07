package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import com.google.common.base.Function;

public class FluentWaitClass {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://omayo.blogspot.com/");
	driver.findElement(By.className("dropbtn")).click();
	// Waiting 10 seconds for an element to be present on the page, checking
	// for its presence once every 2 seconds.
	   Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
	       .withTimeout(Duration.ofSeconds(5))
	       .pollingEvery(Duration.ofSeconds(1))
	       .ignoring(NoSuchElementException.class);
	   WebElement fb = wait.until(new Function<WebDriver, WebElement>() {
	     public WebElement apply(WebDriver driver) {
	       return driver.findElement(By.linkText("Facebook"));
	     }
	   });
	   fb.click();
}
}
