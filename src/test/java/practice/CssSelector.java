package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.findElement(By.cssSelector("input#name")).sendKeys("vijay");
	driver.findElement(By.cssSelector("input.form-control[id=\"email\"]")).sendKeys("viajy@123");
}
}
