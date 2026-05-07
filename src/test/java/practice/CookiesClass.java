    package practice;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CookiesClass {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demo.nopcommerce.com/");
	//To get the size of all the cookies
	Set<Cookie> cookies = driver.manage().getCookies();
	System.out.println(cookies.size());
	//To get the name and value of the cookies
//	for(Cookie cookie : cookies)
//	{
//		System.out.println(cookie.getName()+":"+cookie.getValue());
//	}
	//To add the cookie to the browser
//	Cookie vijay = new Cookie("vijay","ch");
//	driver.manage().addCookie(vijay);
	
//	driver.manage().deleteCookieNamed("vijay");
//	driver.manage().deleteAllCookies();
//	Set<Cookie> cookies = driver.manage().getCookies();
//	System.out.println(cookies.size());
//	driver.navigate().refresh();
//	
//	for(Cookie cookie : cookies)
//	{
//		System.out.println(cookie.getName()+":"+cookie.getValue());
//	} 
	
}
}
