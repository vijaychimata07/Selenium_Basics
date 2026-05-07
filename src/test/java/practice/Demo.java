package practice;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo {
public static void main(String[] args) throws InterruptedException{
	WebDriver driver = new ChromeDriver();
	driver.get("https://demo.nopcommerce.com/");
	driver.manage().addCookie(new Cookie("vijay","ch"));
	Set<Cookie> vijay = driver.manage().getCookies();
	System.out.println(vijay.size());
	for(Cookie cookie: vijay) {
		System.out.println(cookie.getName()+" :"+cookie.getValue());
	}
	Cookie vij= new Cookie("vijay","ch");
	driver.manage().addCookie(vij);
	driver.manage().deleteCookie(vij);
}
}
