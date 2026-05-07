package practice;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploading {
public static void main(String[] args) throws InterruptedException, AWTException {
	WebDriver driver = new ChromeDriver();
	//driver.get("https://demo.automationtesting.in/FileUpload.html");
	//driver.findElement(By.xpath("//input[@id='input-4']")).sendKeys("C:\\Users\\Gopi Chimata\\Downloads\\Chandana Boddula.pdf");
	driver.get("https://www.naukri.com");
	WebElement register = driver.findElement(By.id("register_Layer"));
	JavascriptExecutor js= (JavascriptExecutor)driver;
	js.executeScript("arguments[0].click()", register);
	Thread.sleep(3000);
	WebElement exp = driver.findElement(By.xpath("(//p[@class='main-2'])[1]"));
	js.executeScript("arguments[0].scrollIntoView(true)", exp);
	js.executeScript("arguments[0].click()", exp);
	Thread.sleep(3000);
	driver.findElement(By.xpath("//button[text()='Upload Resume']")).click();
//	js.executeScript("arguments[0].click()", upload);
	String path = "C:\\Users\\Gopi Chimata\\Downloads\\Chandana Boddula.pdf";
	StringSelection selection =new StringSelection(path);
	Clipboard clip =Toolkit.getDefaultToolkit().getSystemClipboard();
	clip.setContents(selection,null);
	Robot r = new Robot();
	r.delay(3000);
	r.keyPress(KeyEvent.VK_CONTROL);
	r.keyPress(KeyEvent.VK_V);
	Thread.sleep(3000);
	r.keyRelease(KeyEvent.VK_CONTROL); 
	r.keyRelease(KeyEvent.VK_V);
	Thread.sleep(3000);
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
}
}
