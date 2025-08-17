package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Common {

	private WebDriver driver;    //private Variable
	  
	  public void setupBrowser(String browser, String url) {
		  
	// OPENING BROWSER	  
		  if(browser.equalsIgnoreCase("chrome"))
			  driver = new ChromeDriver();
		  else if(browser.equalsIgnoreCase("friefox"))
			  driver = new FirefoxDriver();
		  else if(browser.equalsIgnoreCase("edge"))
			  driver = new EdgeDriver();
		  else {
			  System.out.println("valid browser not found hence quit Automation Run");
			  driver.quit();
		  }
		  
	//OPEN URL
		  if(url!="")
			  driver.get(url);
		  else
			  driver.get("about:blank");
	  }
	  
	  public WebDriver getDriver() {  // instance is WebDriver
			return driver;            // return driver object
		}
	  public void closeTab() {
		  driver.close();
	  }
	  public void qutiBrowser() {
		  driver.quit();
	  }
	
}
