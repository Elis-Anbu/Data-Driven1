package rahulshettyTask;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import java.time.Duration;
import java.util.List;

public class RahulShettyPractice {

    WebDriver driver;

    @BeforeClass(alwaysRun = true, description = "Launch the browser and open Rahul Shetty Practice Page")
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "C:\\Drivers\\chromedriver.exe"); 
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
    }

    
    @Test(priority = 1, description = "Verify the page title")
    public void verifyTitle() {
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        }

    
    @Test(priority = 2, description = "Select Radio Button 2", groups = {"regression"})
    public void handleRadioButtons() {
        WebElement radio2 = driver.findElement(By.xpath("//input[@value='radio2']"));
        radio2.click();
       }

    
    @Test(priority = 3, description = "Enter and select India in autocomplete field")
    public void handleSuggestionDropdown() throws InterruptedException {
        WebElement input = driver.findElement(By.id("autocomplete"));
        input.sendKeys("ind");
        Thread.sleep(1000); 
        List<WebElement> options = driver.findElements(By.xpath("//li[@class='ui-menu-item']/div"));
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase("India")) {
                option.click();
                break;
            }
        }
       
    }

    
    @Test(priority = 4, description = "Select Option2 from dropdown")
    public void handleDropdown() {
        WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
        dropdown.click();
        driver.findElement(By.xpath("//option[text()='Option2']")).click();
    }

    
    @Test(priority = 5, description = "Check Option3 checkbox" )
    public void handleCheckbox() {
        WebElement checkbox = driver.findElement(By.id("checkBoxOption3"));
        checkbox.click();
        
    }

    @Test(priority = 6, description = "Handle Alert box" )
    public void handleAlertBox() {
        driver.findElement(By.id("name")).sendKeys("Rahul");
        driver.findElement(By.id("alertbtn")).click();
        String alertText = driver.switchTo().alert().getText();
        System.out.println("Alert Message: " + alertText);
        driver.switchTo().alert().accept();
        
    }

    
    @Test(priority = 7, dependsOnMethods = {"handleAlertBox"}, description = "Verify dependent test")
    public void dependentTest() {
        System.out.println("This test runs only if the alert box test passes");
        
    }


    @AfterClass(enabled = false, description = "Close the browser")
    public void close() {
         {
            driver.quit();
        }
   

}
    }
