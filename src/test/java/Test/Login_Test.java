package Test;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login_Test {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		}
		
		@Test
		
		public void  validLoginTest() throws IOException {
			
			driver.get("https://www.saucedemo.com");
			
			driver.findElement(By.id("user-name")).sendKeys("standar_user");
			driver.findElement(By.id("password")).sendKeys("secret_sauce");
			driver.findElement(By.id("login-button")).click();
			
			String title = driver.getTitle();
			Assert.assertEquals(title, "Swag Labs");
			
			System.out.println("Login Successful");
		}
		@AfterMethod
		public void tearDown() {
			driver.quit();
			
		}
	}
	


