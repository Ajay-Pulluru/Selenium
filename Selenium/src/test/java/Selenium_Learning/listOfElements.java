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

public class listOfElements {
	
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
		
		boolean isChecked = false;
		
		List<WebElement> radiobuttonsList = driver.findElements(By.xpath("//input[@type=\"radio\" and @name=\"cars\"]"));
		int size = radiobuttonsList.size();
		
		System.out.println("Size of the List is " +size);
		
		for(int i=0; i<size ; i++) {
			isChecked = radiobuttonsList.get(i).isSelected();
			
			if (!isChecked) {
				radiobuttonsList.get(i).click();
				Thread.sleep(2000);
				System.out.println("Element at index " +i+ " is Selected? " +radiobuttonsList.get(i).isSelected());
			}
		}
	}

	@After
	public void tearDown() throws Exception {
		Thread.sleep(5000);
		driver.quit();
		System.out.println("After test executed...");
	}
}
