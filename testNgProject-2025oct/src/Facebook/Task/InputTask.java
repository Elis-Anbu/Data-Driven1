package Facebook.Task;


	import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Parameters;
	import org.testng.annotations.Test;
	public class InputTask {
	WebDriver driver;
		
		@BeforeClass (alwaysRun = true)
		public void launch()
		{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		}
		
		@Test (priority = -2, description = "Title of the Page")
		public void getTitle()
		{
			System.out.println(driver.getTitle());
		}
		
		@Test (priority = -1, invocationCount = 10)
		public void getCurrentUrl()
		{
			System.out.println(driver.getCurrentUrl());
		}
		@Parameters({"id,password"})
		@Test (priority = 0)
		public void inputfield(String emialId,String passWord)
		{
		WebElement emailField = driver.findElement(By.name("email"));
		emailField.sendKeys("validemail");
		WebElement passwordField = driver.findElement(By.id("pass"));
		passwordField.sendKeys("validpassword");
		
		}
		@Parameters({"tagName"})
		@Test(priority = 1, enabled = false)
		public void allLinks()
		{
			List<WebElement> aTags = driver.findElements(By.tagName("a"));
			System.out.println(aTags.size());
			for (WebElement aa:aTags)
			{
				System.out.println(aa.getText()+   " ---> "  +aa.getAttribute("href"));
			}
		}
		
		@Test (priority = 2, dependsOnMethods = "inputfield", alwaysRun = true)
		public void createNew()
		{
			WebElement createNewButton = driver.findElement(By.partialLinkText("Create new"));
			createNewButton.click();
		}
		
		
		@AfterClass (alwaysRun = true)
		public void close()
		{
			driver.quit();
		}
	}


