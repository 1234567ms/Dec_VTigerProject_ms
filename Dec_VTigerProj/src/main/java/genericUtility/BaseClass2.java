package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.xml.XmlTest;

public class BaseClass2 {

	public WebDriver driver;
	
@BeforeClass(alwaysRun = true)
public void bcConfig(XmlTest test) throws IOException {
	System.out.println("before class");
	
	String browser = System.getProperty("browser");
	System.out.println("browser value is: "+browser);

	if(browser==null)
	{
		browser=test.getParameter("browser");
	}else {
		FileUTility f = new FileUTility();
		browser = f.getDataFromProperties();
	}
	//System.out.println("browser value is: "+browser);

	//browser launch code--
	
	if(browser.equals("chrome")) {
		driver = new ChromeDriver();
	}else if(browser.equals("edge")) {
		driver = new EdgeDriver();
		
	}else{
		driver = new FirefoxDriver();
	}
	
	
	driver.get("https://www.flipkart.com/");
	driver.manage().window().fullscreen();
	
}
@AfterClass(alwaysRun = true)
public void acConfig() {
	System.out.println("After class");
	driver.quit();
}
}
