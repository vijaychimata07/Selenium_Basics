package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slide {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://jqueryui.com/resources/demos/slider/colorpicker.html");
	WebElement greenColor = driver.findElement(By.xpath("//div[@id='green']"));
	Actions act=new Actions(driver);
	act.dragAndDropBy(greenColor, 100, 150).perform();
	WebElement redColor = driver.findElement(By.xpath("(//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[1]"));
	act.dragAndDropBy(redColor, -100, 125).perform();
	//driver.findElement(By.xpath("(//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[3]"));
	//(//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[1]
	
}
}
