package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.Basetest;

public class Homepage  {
	
		//Page elements,Page method and Page constructor 
		public Homepage(WebDriver driver)
		{
			PageFactory.initElements(driver,this);
		}
		
		@FindBy(linkText="Samsung galaxy s6");
		WebElement product;
		
		public void clickProduct()
		{
			product.click();
		}
		

	}

