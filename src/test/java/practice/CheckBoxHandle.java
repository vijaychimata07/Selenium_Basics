package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxHandle {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
	//Clicking check box using for loop
//	for(int i=0;i<checkboxes.size();i++)
//	{
//		checkboxes.get(i).click();
//	}
	//Clicking check box using for each loop
//	for(WebElement element:checkboxes)
//	{
//		element.click();
//	}
	//Clicking last 3 Checkboxes
//	for(int i=4;i<checkboxes.size();i++)
//	{
//		checkboxes.get(i).click();
//	}
	//Clicking first 3 checkboxes
	for(int i=0;i<3;i++) {
		checkboxes. get(i).click();
	}
	Thread.sleep(3000);
	//if we want to click specific check box
//	for(int i=0;i<checkboxes.size();i++)
//	{
//		if(i==0||i==2||i==4||i==5)
//		{
//			continue;
//		}
//			checkboxes.get(i).click();
//	}
//	for(int i=0;i<checkboxes.size();i++)
//		if(checkboxes.get(i).isSelected())
//		{
//			checkboxes.get(i).click();
//		}
//	for(int i=0;i<checkboxes.size();i++)
//		if(checkboxes.get(i).isEnabled())
//		{
//			checkboxes.get(i).click();
//		}
	for(int i=0;i<checkboxes.size();i++)
		if(checkboxes.get(i).isDisplayed())
		{
			checkboxes.get(i).click();
		}
	
}
}
