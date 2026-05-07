package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Methods {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com");
//	driver.navigate().to("https://www.instagram.com");
//	driver.navigate().back();
//	driver.navigate().forward();
//	driver.navigate().refresh();
//	driver.get("https://www.instagram.com");
//	driver.switchTo().newWindow(WindowType.TAB);
//	driver.get("https://www.flipkart.com");
//	driver.switchTo().newWindow(WindowType.TAB);
//	dr iver.get("https://www.amazon.com");
//	driver.close();
//	driver.quit();
//	String title=driver.getTitle();
//	System.out.println(title);
//	String url=driver.getCurrentUrl();
//	System.out.println(url);
//	String source=driver.getPageSource();
//	System.out.println(source) ;
//	String window=driver.getWindowHandle();
//	System.out.println(window);
	
	
}
}
