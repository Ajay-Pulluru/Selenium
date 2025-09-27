package Selenium_Learning;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class browserMethodsSession {

	public static void main(String[] args) throws InterruptedException {
		

WebDriver driver = new ChromeDriver();
		
		//Note: Browser Methods are always deals with the browser except getText().
		
		driver.get("https://ultimateqa.com/automation");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[@title=\"Follow on LinkedIn\"]")).click();
		Thread.sleep(10000);
		
		//Close(); (It will close only the single tab.)
//		driver.close();

		
		//Quit(); (It will close all the tabs opened in a browser.)
		driver.quit();
		
	}

}
