package practice;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsHandle {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.naukri.com");
		String parent = driver.getWindowHandle();
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com");
		String child = driver.getWindowHandle();
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.instagram.com");
		String subchild = driver.getWindowHandle();
		driver.switchTo().window(parent); 
//		Set<String> allWindows = driver.getWindowHandles();
//		for(String vijay:allWindows)   
//		{
//			if(vijay.equals(parent))
//			{
//				driver.switchTo().window(vijay);
//			}
//		}
	}
}
