package test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import utils.Common;

public class BaseTest {
    public static WebDriver driver;   //define Variable
    Common common;                    // Common = CLASS .....import Common Utils
	
    @Parameters({"browser", "url"})   //pass as Parameter...Value or attribute or Set of conditions  
	@BeforeTest
	public void beforeTest(String browser, String url) {
		common = new Common();        // INVOKE METHOD- COMMON -to support an action or arguement
		common.setupBrowser(browser, url);
		driver = common.getDriver();
	}
	
	@AfterTest
	public void afterTest() {
		common.qutiBrowser();
	}
}
