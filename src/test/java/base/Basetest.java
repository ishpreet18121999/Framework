package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import page.Homepage;

public class Basetest {
	protected WebDriver driver;
	@BeforeClass
	public void setup();
	{
	  
		  WebDriverManager.chromedriver().setup();
		  WebDriver driver =new ChromeDriver();
		  driver.get("https://demoblaze.com/index.html");
		  driver.manage().window().maximize();
		  Homepage homepage = new Homepage(driver);
		  homepage.clickProduct();
	 
}
}
