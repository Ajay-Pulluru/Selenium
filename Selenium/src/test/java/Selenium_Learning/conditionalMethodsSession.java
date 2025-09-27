package Selenium_Learning;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class conditionalMethodsSession {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		// Note: Conditional Methods are always deals with the WebElements not with the browser.
		
		//isDisplayed();
		boolean practiceForm = driver.findElement(By.className("practice-form-wrapper")).isDisplayed();
		System.out.println(practiceForm); // result: true
			
		
		WebElement hobbies = driver.findElement(By.id("hobbies-checkbox-1"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", hobbies);
		
		//isEnabled();  (It will check whether element is allow us to select or not.)
		boolean hobbiesCheckbox = hobbies.isEnabled();
		System.out.println(hobbiesCheckbox); 
		
		//isSelected();
		// -- unchecked (expected False)
		boolean hobbiesuncheck = hobbies.isSelected();
		System.out.println(hobbiesuncheck); // Result: False

		  // -- checked (expected True)
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", hobbies);
		boolean hobbiesChecked = hobbies.isSelected();
		System.out.println(hobbiesChecked); // Result: true
		
		driver.close();
	}

}
