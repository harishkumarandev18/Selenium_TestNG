package TestNG_Example;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class dataProvider_Example {
	
	WebDriver driver;
	public static String searchBar = "//textarea[@title='Search']";
	public static String searchBtn = "(//input[@value='Google Search'])[2]";
	
	@BeforeMethod
	public void getBrowser() {

		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
	}
	
	@DataProvider(name="Google")
	public Object[][] method(){
		return new Object[][] {{"TestNG"},{"Selenium"}};
	}
	
	@Test(priority=0, dataProvider="Google")
	public void testGoogle(String value) {
		
		String expectTitle = "Google";
		String actualTitle = driver.getTitle();
		System.out.println("Actual Title: " + actualTitle);
		Assert.assertEquals(expectTitle, actualTitle);
		
		driver.findElement(By.xpath(searchBar)).sendKeys(value);
		driver.findElement(By.xpath(searchBar)).sendKeys(Keys.ENTER);
		System.out.println("Google search: "+ value +" - Successful");
	}
	
	@AfterMethod
	public void closeBrowser() {
		
		driver.close();
	}
}