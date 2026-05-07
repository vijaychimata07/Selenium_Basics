package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.findElement(By.xpath("//input[@id='name']")).sendKeys("vijay");
	driver.findElement(By.xpath("(//input[@class='form-control'])[2]")).sendKeys("vijay@gmail.com");
}
}
