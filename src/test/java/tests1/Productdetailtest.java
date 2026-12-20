package tests1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import page.Homepage;
import page.productdetailpage;

public class Productdetailtest {
	
  @Test
  public void Homepagetest() {
	  WebDriverManager.chromedriver().setup();
	  WebDriver driver =new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  driver.get("https://demoblaze.com/index.html");
	  driver.manage().window().maximize();
	  Homepage homepage = new Homepage(driver);
	  homepage.clickProduct();

	  productdetailpage product = new productdetailpage(driver);
	  product.Addcart();
	  driver.switchTo().alert().accept();

      driver.quit();
	  
  }
  }

