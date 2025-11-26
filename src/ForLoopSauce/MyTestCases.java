package ForLoopSauce;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestCases {

    WebDriver driver = new EdgeDriver();
    String MyWebsite="https://www.saucedemo.com/";
    
    @BeforeTest
    public void SauceSetup() {
        driver.get(MyWebsite);
    	driver.manage().window().maximize();
    	
    	
    	
    	
   }
    
    @Test(priority=1)
    public void SauceSignIn() {
    	WebElement UserName=driver.findElement(By.id("user-name"));
    	WebElement Password=driver.findElement(By.id("password"));
    	WebElement Login =driver.findElement(By.id("login-button"));	
    	UserName.sendKeys("standard_user");	
    	Password.sendKeys("secret_sauce");
    	Login.click();	
    	List<WebElement> AddItems =driver.findElements(By.cssSelector(".btn.btn_primary.btn_small.btn_inventory"));
       for(int i=0;i<AddItems.size();i++) {
    	   AddItems.get(i).click();
    	   
       }
    	
    }
    @Test(priority=2)
    public void RemoveCart() {
    	
    	List<WebElement> RemoveItems =driver.findElements(By.cssSelector(".btn.btn_secondary.btn_small.btn_inventory"));
        for(int i=0;i<RemoveItems.size();i++) {
        	RemoveItems.get(i).click();
     	   
        }
    	
    	
    	
    }
  

  
    
    
    
    

     @AfterTest
    public void SauceClose() {

    }
}