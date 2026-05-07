package practice;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath2 {
public static void main(String[] args) {
	WebDriver driver =new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	 List<WebElement> elements = driver.findElements(By.xpath("//div[@class='css-g5y9jx']"));
	int size = elements.size();
	System.out.println(size);
	for (WebElement totalele : elements) {
		String text = totalele.getText();
		System.out.println(text);
	}
}
}
