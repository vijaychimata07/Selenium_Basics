package practice;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;


public class Screenshot2 {
public static void main(String[] args) throws IOException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.google.com");
	WebElement img = driver.findElement(By.cssSelector("svg.lnXdpd"));
	File src = img.getScreenshotAs(OutputType.FILE);
	File dest = new File("C:\\Users\\Gopi Chimata\\Pictures\\Saved Pictures\\vijay.png");
	Files.copy(src, dest);
	
}
}
