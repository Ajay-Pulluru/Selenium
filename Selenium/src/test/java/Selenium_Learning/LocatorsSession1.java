package Selenium_Learning;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsSession1 {

	public static void main(String[] args) throws InterruptedException {
		
        WebDriver driver = new ChromeDriver();
		
		driver.get("https://qa-practice.netlify.app/auth_ecommerce.html");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@name='emailAddress']")).sendKeys("admin@admin.com" + Keys.TAB);
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123" + Keys.ENTER);
		
		
		//By.id:
		  /*
		   * 1. We can get the element through ID by using method "By.id("id_name").
		   */
		boolean prooodSection = driver.findElement(By.id("prooood")).isDisplayed(); 
		// 
		/*
		 * Here we have mentioned boolean datatype as displaying will return us whether is true or false.
		 */
		System.out.println(prooodSection); // It will print "True" as id="prood" is visible.
		
		
		//By.className:
		  /*
		   * 1. Class is an attribute within tag element which is used mostly for the set of elements.
		   */
		List<WebElement> sectionHeader = driver.findElements(By.className("shop-item")); 
		  //
		  /*
		   * Here I have used "findElements()" method. Because there are many classes with the same name. 
		   * So, Here this findElements() method wil returm us the list or may be a set.
		   * Here I have used list because the set will remove duplicates whereas list cannot.
		   */
		System.out.println(sectionHeader.size()); // As we know size() method will give the total count of the list. So, we the output 5.
		
		
		//By.tagName:
		  /*
		   * 1. tagName refers to the main tag element from the HTML doc of the web page.
		   * 2. Here the img refers to the tagName which is used to attach images in the webpage.
		   * 3. With the use of that element we can count no.of images in the web page.
		   */
		List<WebElement> totalImages = driver.findElements(By.tagName("img"));
		System.out.println(totalImages.size());
		
		
		//linkedText:
		  /*
		   * 1. Here the linkedText method is nothing but the link have the text name.
		   * 2. In the example: We mention "Contact" in that method, Which means name of that link(href="/contact-us").
		   */
		WebElement contactLink = driver.findElement(By.linkText("Contact"));
		contactLink.click();
		Thread.sleep(2000);
		driver.navigate().back();
		
		//partialLinkText:
		  /*
		   * 1. This same as LinkedText Method but here this method looks for the link which the name contains text.
		   * 2. Like it will get "Contacts and Contact".
		   * 3. Mostly this method is not preferable, because the browser will get confused on which element it needs to perform the action.
		   */
		WebElement partialTextContact = driver.findElement(By.partialLinkText("Contact"));
		partialTextContact.click();
		Thread.sleep(2000);
		driver.navigate().back();

	}

}
