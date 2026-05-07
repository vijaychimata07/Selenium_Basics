package practice;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("http://www.deadlinkcity.com/");
	List<WebElement> links = driver.findElements(By.tagName("a"));
	System.out.println(links.size());
	int brokenLink=0;
	for(WebElement link:links)
	{
		try
		{
		String hrefValue=link.getAttribute("href");
		if(hrefValue==null||hrefValue.isEmpty())
		{
			System.out.println("href value is null or empty so not possible to check");
			continue;
		}
		URL linkurl = new URL(hrefValue);
		HttpURLConnection conn=(HttpURLConnection)linkurl.openConnection();
		conn.connect();
		if(conn.getResponseCode()>=400) {
			System.out.println(hrefValue+"==========broken link");
			brokenLink++;
		}
		else
		{
			System.out.println(hrefValue+"=============Non broken links");
		}
		}
		catch(Exception e) {
			
		}
	}
	System.out.println(brokenLink);
}
}
