package SeleniumSession;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsUtil {
	
	static WebDriver driver;

	public static void main(String[] args) {
		driver =new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By links=By.tagName("a");
		By images =By.tagName("img");
		int totalLinks=getElementsCount(links);
		int totalImages=getElementsCount(images);
	    System.out.println("Total Links: "+totalLinks);
	    System.out.println("Total Images: "+totalImages);
	    List<String> actualLinksTextList = getElementsTextList(links);
	    for(String e:actualLinksTextList) {
	    	System.out.println(e);
	    }
	    if(actualLinksTextList.contains("Login")) {
	    	System.out.println("LOgin is Present--Pass ");
	    }
	    if(actualLinksTextList.contains("MP3 Players")) {
	    	System.out.println("MP3 Players is Present--Pass ");
	    }
	    List<String> expList=Arrays.asList("Login","Register","Newsletter","Order History","About Us");
	    if(actualLinksTextList.containsAll(expList)) {
	    	System.out.println("All Important links are present");
	    }
	}
	
	public static List<String> getElementsTextList(By locator) {
		List<WebElement> eleList=getElements(locator);
		List<String> eleListText=new ArrayList<String>();
		for(WebElement e: eleList) {
			String text=e.getText();
			if(text.length()!=0) {
				eleListText.add(text);
			}
		}
		return eleListText;
	}
	public static int getElementsCount(By locator) {
		return getElements(locator).size();
	}
	
	public static List<WebElement> getElements(By locator){
		return driver.findElements(locator);
	}

}
