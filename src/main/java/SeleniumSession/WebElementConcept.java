package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {

	static WebDriver driver;
	public static void main(String[] args) {
	driver=new ChromeDriver();
	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	
	//1st
	driver.findElement(By.id("input-email")).sendKeys("tome@gmail.com");
	driver.findElement(By.id("input-password")).sendKeys("password");
     
	//2nd
	WebElement  emailEle=driver.findElement(By.id("input-email"));
	WebElement pwdEle =driver.findElement(By.id("input-password"));
	emailEle.sendKeys("tome@gmail.com");
	pwdEle.sendKeys("password");
	
	//3rd By locator
	
	
	}

}
