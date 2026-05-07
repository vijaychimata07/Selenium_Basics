package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.google.com");
	WebElement gmail = driver.findElement(By.linkText("Gmail"));
	Actions a = new Actions(driver);
	//a.moveToElement(gmail).click().perform();
	//a.moveToElement(gmail).contextClick().perform();
	//a.click(gmail).perform();
	//a.moveToElement(gmail).doubleClick().perform();
	a.contextClick(gmail).perform();
	a.scrollToElement(gmail).perform();
}
}
