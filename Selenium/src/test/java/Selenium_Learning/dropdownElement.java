package Selenium_Learning;

import java.time.Duration;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownElement {
	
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
		
		WebElement element = driver.findElement(By.id("carselect"));
		
		Select sel = new Select(element);
		
		Thread.sleep(2000);
		System.out.println("Select Benz by Value");
		sel.selectByValue("benz");
		
		Thread.sleep(2000);
		System.out.println("Select Honda by Index");
		sel.selectByIndex(2);
		
		Thread.sleep(2000);
		System.out.println("Select BMW by Text");
		sel.selectByVisibleText("BMW");
		
		Thread.sleep(2000);
		System.out.println("Print all the options");
		List<WebElement> options = sel.getOptions();
		
		int size = options.size();
		
		for(int i=0; i<size; i++) {
			
			String optionName = options.get(i).getText();
			System.out.println(optionName);
		}
		
	}

	@After
	public void tearDown() throws Exception {
		Thread.sleep(5000);
		driver.quit();
		System.out.println("After test executed...");
	}
}
