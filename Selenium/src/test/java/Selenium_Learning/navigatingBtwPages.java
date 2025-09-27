package Selenium_Learning;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigatingBtwPages {
	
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
	public void test() throws InterruptedException {
		driver.get(baseURL);
		
		//getTitle() method:
		String title = driver.getTitle();
		System.out.println(title);
		
		//getCurrentUrl() method:
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		
		//navigatetoUrl:
		String navigatetoUrl = "https://www.letskodeit.com/login";
		driver.navigate().to(navigatetoUrl);
		System.out.println("Navigating to New Url...");
		currentUrl = driver.getCurrentUrl();
		System.out.println("Navigated url is.. " +currentUrl);
		
		Thread.sleep(10000);
		//navigateback(); method:
		driver.navigate().back();
		System.out.println("Navigating to previous Url...");
		currentUrl = driver.getCurrentUrl();
		System.out.println("Navigated url is.. " +currentUrl);
		
		Thread.sleep(10000);
		//navigateForward();method:
		driver.navigate().forward();
		System.out.println("Navigating to New Url...");
		currentUrl = driver.getCurrentUrl();
		System.out.println("Navigated url is.. " +currentUrl);
		
		Thread.sleep(10000);
		//refresh() method:
		driver.navigate().refresh();
		System.out.println("refreshing the page...");
		currentUrl = driver.getCurrentUrl();
		System.out.println("Navigated url is.. " +currentUrl);
	}

	@After
	public void tearDown() throws Exception {
		System.out.println("Quiting the browser...");
		driver.quit();
	}


}
