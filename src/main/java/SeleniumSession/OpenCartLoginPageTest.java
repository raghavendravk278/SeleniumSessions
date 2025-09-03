package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class OpenCartLoginPageTest {

	public static void main(String[] args) {
		BrowserUtil brUtil = new BrowserUtil();
		WebDriver driver = brUtil.initDriver("chrome");
		
		brUtil.launchUrl("`");
		
		String title = brUtil.getPageTitle();
		VerificationUtil.verifyEquals(title, "Register Account");
		
		By firstName = By.id("input-firstname");
		By lastName = By.id("input-lastname");
		//By lastName = By.className("col-sm-2 control-label");
		//By email = By.id("input-email");
		By email = By.xpath("//*[@id=\"input-email\"]");
		//By telephone = By.id("input-telephone");
		By telephone =By.cssSelector("#input-telephone");
		
		By password = By.id("input-password");
		By passConfirm = By.name("confirm");
		By privatePolicy = By.xpath("//*[@id=\"content\"]/form/div/div/input[1]");
		By continueBTN = By.xpath("//*[@id=\"content\"]/form/div/div/input[2]");
		By account =By.xpath("//*[@id=\"content\"]/h1");
		
		
		ElementUtil eleUtil = new ElementUtil(driver);
		
		eleUtil.doSendKeys(firstName, "Raghavendra");
		eleUtil.doSendKeys(lastName, "Kulkarni");
		eleUtil.doSendKeys(email, "rag2@email.com");
		eleUtil.doSendKeys(telephone, "9845612");
		eleUtil.doSendKeys(password, "friday7");
		eleUtil.doSendKeys(passConfirm, "friday7");
		eleUtil.doClick(privatePolicy);
		eleUtil.doClick(continueBTN);
		//brUtil.quitBrowser();
	    String actual=eleUtil.doElementGetText(account);
		
		VerificationUtil vutil=new VerificationUtil();
	if(vutil.verifyEquals(actual, "Your Account Has Been Created!")){
		System.out.println("Account Created");
		
	}

	}

	}


