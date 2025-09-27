package Selenium_Learning;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicActions {

	WebDriver driver;
	String baseURL;
	
	@Before
	public void setUp() throws Exception {
		driver = new ChromeDriver();
		baseURL = "https://www.letskodeit.com/home";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		System.out.println("Before test executed...");
	}

	@Test
	public void test() {
		driver.get(baseURL);
		WebElement signIn = driver.findElement(By.xpath("//a[@href=\"/login\"]"));
		signIn.click();
		System.out.println("Clicked on the sign in button...");
		
		WebElement userNameField = driver.findElement(By.xpath("//form[@name=\"loginform\"]//input[@id=\"email\"]"));
		WebElement passwordField = driver.findElement(By.xpath("//form[@name=\"loginform\"]//input[@id=\"login-password\"]"));
		
		userNameField.sendKeys("test@gmail.com");
		passwordField.sendKeys("test123");
		System.out.println("Entered username and password...");
		
		userNameField.clear();
		System.out.println("Cleared the user name...");
	}
	
	@After
	public void tearDown() throws Exception {
		driver.quit();
		System.out.println("After test executed...");
	}


}
