package Selenium_Learning;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class hiddenElementsTest {
	
	WebDriver driver;
	String baseURL;

	@Before
	public void setUp() throws Exception {
		driver = new ChromeDriver();
		baseURL = "https://www.letskodeit.com/practice";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		System.out.println("Before test executed...");
	}
	
	@Test
	public void test() throws InterruptedException {
		driver.get(baseURL);
		
		WebElement element = driver.findElement(By.id("displayed-text"));
		System.out.println("Element is displayed? " +element.isDisplayed());
		
		Thread.sleep(2000);
		WebElement hidenBtn = driver.findElement(By.id("hide-textbox"));
		System.out.println("Hidden button is clicked");
		hidenBtn.click();
		
		System.out.println("Element is displayed? " +element.isDisplayed());
		
		Thread.sleep(2000);
		WebElement showBtn = driver.findElement(By.id("show-textbox"));
		System.out.println("Show button is clicked");
		showBtn.click();
		
		System.out.println("Element is displayed? " +element.isDisplayed());
	}

	@After
	public void tearDown() throws Exception {
		Thread.sleep(5000);
		driver.quit();
		System.out.println("After test executed...");
	}


}
