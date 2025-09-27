package Selenium_Learning;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getCommandsSession {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		//Note: Get commands are always deals with the browser except getText().
		
		// get(URL);
		driver.get("https://ultimateqa.com/automation");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		// getTitle();
		String pageTitle = driver.getTitle();
		System.out.println(pageTitle); // result: Automation Practice - Ultimate QA
		
		// getUrl();
		String pageUrl = driver.getCurrentUrl();
		System.out.println(pageUrl); // result: https://ultimateqa.com/automation
		
		//getWindowHandle();
		String windowID = driver.getWindowHandle();
		System.out.println(windowID); // result: A9C872A3BFB11EAE37EB49BCD63169E1 (This is Dynamic for every single run)
		
		// getWindowHandles();
		driver.findElement(By.xpath("//a[@title=\"Follow on LinkedIn\"]")).click();
		Thread.sleep(5000);	
		Set<String> windowIDs = driver.getWindowHandles();
		System.out.println(windowIDs); // result: [3C3C64185F5B61F821D4C2AD3348D93D, F50BD2746B97020380BB2976AF488C2D] (This is Dynamic for every single run)
		
		
	}

}
