package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrames {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_form_submit");
	//value(id or name)
//	driver.switchTo().frame("iframeResult");
	//index number
//	driver.switchTo().frame(1);
	driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='iframeResult']")));
	WebElement frame = driver.findElement(By.xpath("//input[@id='fname']"));
	Thread.sleep(2000);
	frame.clear();
	Thread.sleep(2000);
	frame.sendKeys("vijay");
}
}
