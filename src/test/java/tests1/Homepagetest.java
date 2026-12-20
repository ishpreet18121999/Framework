package tests1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import base.Basetest;
import io.github.bonigarcia.wdm.WebDriverManager;
import page.Homepage;



public class Homepagetest extends Basetest {
  @Test
  public void Homepagetest() {
	//  WebDriverManager.chromedriver().setup();
	//  WebDriver driver =new ChromeDriver();
	 // driver.get("https://demoblaze.com/index.html");
	//  driver.manage().window().maximize();
	  Homepage homepage = new Homepage(driver);
	  homepage.clickProduct();
 
  }
}

