package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssValue {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	WebElement strtbtn = driver.findElement(By.xpath("//button[@name='start']"));
	String bgcolor = strtbtn.getCssValue("background-color");
	System.out.println(bgcolor);
	String fontsize = strtbtn.getCssValue("font-size");
	System.out.println(fontsize);
	String borderRadius = strtbtn.getCssValue("border-radius");
	System.out.println(borderRadius);
}
}
