package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.get("https://ui.vision/demo/webtest/frames/");
	driver.switchTo().frame(0);
	WebElement frame1 = driver.findElement(By.xpath("//input[@name='mytext1']"));
	frame1.sendKeys("vijay");
	Thread.sleep(1000);
	frame1.clear();
	driver.switchTo().defaultContent();
	driver.switchTo().frame(1);
	WebElement frame2 = driver.findElement(By.xpath("//input[@name='mytext2']"));
	frame2.sendKeys("chnadana");
	Thread.sleep(1000);
	frame2.clear();
	driver.switchTo().defaultContent();
	driver.switchTo().frame(2);
	WebElement frame3 = driver.findElement(By.xpath("//input[@name='mytext3']"));
	frame3.sendKeys("ramcharan");
	Thread.sleep(1000);
	frame3.clear();
	driver.switchTo().defaultContent();
	driver.switchTo().frame(3);
	WebElement frame4 = driver.findElement(By.xpath("//input[@name='mytext4']"));
	frame4.sendKeys("murali");
	Thread.sleep(1000);
	frame4.clear();
	driver.switchTo().defaultContent();
}
}
