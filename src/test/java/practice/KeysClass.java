package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeysClass {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.findElement(By.id("name")).sendKeys("vijay",Keys.TAB,"vijay@gmail.com",Keys.TAB,
			"987654321",Keys.TAB,"Hyderabad",Keys.TAB,Keys.ENTER);
	driver.findElement(By.id("male")).click(); 
	
}
}
