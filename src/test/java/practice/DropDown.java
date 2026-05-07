package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get( "https://testautomationpractice.blogspot.com/");
	Thread.sleep(2000);
	WebElement country = driver.findElement(By.cssSelector("#country"));
	Select sel= new Select(country);
//	sel.selectByVisibleText("India");
//	sel.selectByValue("india");
	sel.selectByIndex(9);
    
	
	
}
}
