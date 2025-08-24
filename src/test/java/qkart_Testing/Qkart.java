package qkart_Testing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Qkart 
{
    WebDriver driver;
	
	@BeforeTest
	@Parameters("browser")
	 
	public void setup(String browser)
	{
		if(browser.equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		
		else if(browser.equalsIgnoreCase("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        
	}
	
	
    @BeforeMethod
	
	public void url()
	{
		driver.get("https://crio-qkart-frontend-qa.vercel.app/");
	}
    
    
    
    @Test(priority = 1)
    public void testHomePageTitle() 
    {
        String title = driver.getTitle();
        Assert.assertEquals(title, "QKart", "Homepage title is incorrect");
        System.out.println("Homepage title is correct.");
    }

    
    
    @Test(priority = 2)
    public void testRegister() 
    {
        driver.findElement(By.xpath("//button[text()='Register']")).click();
        driver.findElement(By.id("username")).sendKeys("Avelinn2255");
        driver.findElement(By.id("password")).sendKeys("avln12345");
        driver.findElement(By.id("confirmPassword")).sendKeys("avln12345");
        driver.findElement(By.xpath("//button[text()='Register Now']")).click();
    }
    
    

    @Test(priority = 3)
    public void testLogin() 
    {
        driver.findElement(By.xpath("//button[text()='Login']")).click();
        driver.findElement(By.id("username")).sendKeys("Avelinn2255");
        driver.findElement(By.id("password")).sendKeys("avln12345");
        driver.findElement(By.xpath("//button[text()='Login to QKart']")).click();
    }
     
    
    
    @Test(priority = 4)
    public void testSearchResultVisible() throws InterruptedException 
    {
        driver.findElement(By.xpath("//button[text()='Login']")).click();
        driver.findElement(By.id("username")).sendKeys("Avelinn2255");
        driver.findElement(By.id("password")).sendKeys("avln12345");
        driver.findElement(By.xpath("//button[text()='Login to QKart']")).click();

        driver.findElement(By.xpath("//input[@placeholder='Search for items/categories']")).sendKeys("Wallet");

        Thread.sleep(2000);

        boolean productVisible = driver.findElements(By.xpath("//div[contains(@class,'MuiCard-root')]")).size() > 0;
        Assert.assertTrue(productVisible, "No product found for the search query.");
        System.out.println("Product search is working, results are visible.");
    }
    
    
    
    @Test(priority = 5)
    public void testLogout() 
    {
        driver.findElement(By.xpath("//button[text()='Logout']")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//button[text()='Login']")).isDisplayed());
        System.out.println("Logout successful");
    }


}
