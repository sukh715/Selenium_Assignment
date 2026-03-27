package assignment;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class Selenium_assignment {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.saucedemo.com");
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		
		String title=driver.getTitle();
        Assert.assertEquals(title, "Swag Labs");
        
		String url=driver.getCurrentUrl();
        Assert.assertEquals(url, "https://www.saucedemo.com/inventory.html");
		
		driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).click();
		String productName=driver.findElement(By.xpath("//div[@class='inventory_details_name large_size']")).getText();
        Assert.assertEquals(productName, "Sauce Labs Backpack");
		
		String producturl=driver.getCurrentUrl();
		Assert.assertTrue(producturl.contains("id=4"));

		driver.findElement(By.id("add-to-cart")).click();
		String itemNo=driver.findElement(By.xpath("//a[@class='shopping_cart_link']//span")).getText();
        Assert.assertEquals(itemNo, "1");
		
		
		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
		String itemName=driver.findElement(By.className("inventory_item_name")).getText();
        Assert.assertEquals(itemName, "Sauce Labs Backpack");
		
		String quantity=driver.findElement(By.className("cart_quantity")).getText();
        Assert.assertEquals(quantity, "1");
		
		driver.quit();
		
		
	}

}
