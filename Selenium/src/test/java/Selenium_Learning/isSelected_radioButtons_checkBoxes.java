package Selenium_Learning;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isSelected_radioButtons_checkBoxes {
	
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
	public void tearDown() throws Exception {
		driver.get(baseURL);
		
		WebElement bmwRadioButton = driver.findElement(By.id("bmwradio"));
		bmwRadioButton.click();
		
		Thread.sleep(2000);
		WebElement benzRadioButton = driver.findElement(By.id("benzradio"));
		benzRadioButton.click();
		
		WebElement bmwCheckbox = driver.findElement(By.id("bmwcheck"));
		bmwCheckbox.click();
		
		WebElement benzCheckbox = driver.findElement(By.id("benzcheck"));
		benzCheckbox.click();
		
		WebElement hondaCheckbox = driver.findElement(By.id("hondacheck"));
		hondaCheckbox.click();
		
		System.out.println("BMW Radio Button is Checked? " +bmwRadioButton.isSelected());
		
		System.out.println("Benz Radio Button is Checked? " +benzRadioButton.isSelected());
		
		System.out.println("BMW CheckBox is Checked? " +bmwCheckbox.isSelected());
		
		System.out.println("Benz CheckBox is Checked? " +benzCheckbox.isSelected());
		
		System.out.println("Honda CheckBox is Checked? " +hondaCheckbox.isSelected());
	}

	@After
	public void test() throws InterruptedException {
		Thread.sleep(5000);
		driver.quit();
		System.out.println("After test executed...");
	}

}
