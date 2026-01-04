package TestNG_Example;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;

public class googleTest {
	
	WebDriver driver;
	public static String searchBar = "//textarea[@title='Search']";
	public static String searchBtn = "(//input[@value='Google Search'])[2]";
	
	@BeforeTest
	public void getBrowser() {

		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
	}
	
	@Test(priority=0)
	public void testGoogle() {
		
		String expectTitle = "Google";
		String actualTitle = driver.getTitle();
		System.out.println("Actual Title: " + actualTitle);
		Assert.assertEquals(expectTitle, actualTitle);
	}
	
	@Test(priority=1)
	public void googleSearch() {
		
		driver.findElement(By.xpath(searchBar)).sendKeys("TestNG");
		driver.findElement(By.xpath(searchBar)).sendKeys(Keys.ENTER);
		System.out.println("Google search: TestNG - Successful");
	}
	
	@AfterTest
	public void closeBrowser() {
		
		driver.close();
		driver.quit();
	}
}