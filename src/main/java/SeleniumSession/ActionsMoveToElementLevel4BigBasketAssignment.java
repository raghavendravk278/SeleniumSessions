package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElementLevel4BigBasketAssignment {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");	
		driver.manage().window().maximize();
		By menuLevel1 = By.xpath("(//span[text()='Shop by'])[2]");
		  
	    Actions act = new Actions(driver);
		driver.findElement(menuLevel1).click();
		
	    By menuLevel1Items=By.xpath("//div[contains(@id,'headlessui-menu-items-:Rimkj6:')]//nav[contains(@class,'jsx-1259984711')]/ul[contains(@class,'jsx-1259984711 w-56 px-2.5')][1]/li/a[contains(@class,'CategoryTree___StyledLink-sc-8wbym9-0')]");
	    List<WebElement> eleCount1=driver.findElements(menuLevel1Items);
	    //for(WebElement e1: eleCount1)
	    for(int i=0;i<=eleCount1.size()-1;i++){
	    System.out.println("*******-Menu Item1-**********");
	    act.moveToElement(eleCount1.get(i)).perform();
		Thread.sleep(1000);
	    System.out.println(eleCount1.get(i).getText());
	    System.out.println("&&&&&&&&&&&-Menu Item2-&&&&&&&&");
	    By menuLevel2Items=By.xpath("//div[contains(@id,'headlessui-menu-items-:Rimkj6:')]//nav[contains(@class,'jsx-1259984711')]/ul[contains(@class,'jsx-1259984711 w-56 px-2.5')][2]/li/a");
	    List<WebElement> eleCount2=driver.findElements(menuLevel2Items);
	    System.out.println(eleCount2.size());
	    
	    //for(WebElement e2: eleCount2)
	    for(int j=0;j<=eleCount2.size()-1;j++){
	    act.moveToElement(eleCount2.get(j)).perform();	
	    System.out.println(eleCount2.get(j).getText());
	 	}
	    System.out.println("$$$$$$-Menu Item3-$$$$$$$$$$$$$$");
	    By menuLevel3Items=By.xpath("//div[contains(@id,'headlessui-menu-items-:Rimkj6:')]//nav[contains(@class,'jsx-1259984711')]/ul[contains(@class,'jsx-1259984711 w-56 px-2.5')][3]/li/a");
	    List<WebElement> eleCount3=driver.findElements(menuLevel3Items);
	    System.out.println(eleCount3.size());
	    //for(WebElement e3: eleCount3)
	    for(int k=0;k<=eleCount3.size()-1;k++){
	    	act.moveToElement(eleCount3.get(k)).perform();
	    	if(eleCount3.get(k).getText() != null) {
	    	System.out.println(eleCount3.get(k).getText());
	    	}
	 	}
	    System.out.println();
	    }
	}
	
}
