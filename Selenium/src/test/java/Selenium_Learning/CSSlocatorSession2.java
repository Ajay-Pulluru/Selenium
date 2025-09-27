package Selenium_Learning;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSlocatorSession2 {

	public static void main(String[] args) throws InterruptedException {
			
	        WebDriver driver = new ChromeDriver();
			
			driver.get("https://qa-practice.netlify.app/auth_ecommerce.html");
			driver.manage().window().maximize();
			
			driver.findElement(By.xpath("//input[@name='emailAddress']")).sendKeys("admin@admin.com" + Keys.TAB);
			
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123" + Keys.ENTER);
			
			/*
			 * 1.Tag and ID: While using the CSS structure using ID name to write any path for element then we notate the ID as #.
			 * For example: input#firstName (Tagname#ID_name) or #firstName (#ID_name).
			 */
			 
			driver.findElement(By.cssSelector("div#content")).isDisplayed();
			Thread.sleep(2000);
			
			/*
			 * 2.Tag and class: While using the CSS structure using class name to write any path for element then we notate the class with (.).
			 * For example: input.firstName (Tagname.class_name) or .firstName (.class_name).
			 */
			
			driver.findElement(By.cssSelector("button.btn.btn-primary.shop-item-button")).click();
			Thread.sleep(2000);
			
			/*
			 * 3.Tag and Attribute: While using the CSS structure using atribute name to write any path for element then we notate the input[name="...."] with .
			 * For example: input[name="firstname"] (Tagname[attribute="...."]) or [name="firstname"] ([attribute="...."])).
			 */
			
			driver.findElement(By.cssSelector("div.cart-quantity button[type=\"button\"]")).click();
			Thread.sleep(2000);
			
			/*
			 * 4.Tag class and Attribute: While using the CSS structure using class and atribute name to write any path for element then we notate the input.class_name[name="...."] with .
			 * For example: input.firstName[name="firstname"] (TagName.class_name[attribute="...."]) or .firstName[name="firstname"] (.class_name[attribute="...."])).
			 */
			
			driver.findElement(By.cssSelector("button.navbar-btn[type=\"button\"]")).click();
			Thread.sleep(2000);

	}

}
