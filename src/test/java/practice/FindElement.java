package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElement {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://practicetestautomation.com/practice-test-login/");
	WebElement vijay= driver.findElement(By.id("username"));
	vijay.sendKeys("Vijay123"); 
	Thread.sleep(3000);
	vijay.clear();
	vijay.sendKeys("Vijay 113");
	driver.findElement(By.name("password")).sendKeys("23456");
	driver.findElement(By.className("btn")).click(); 
	
}
}
