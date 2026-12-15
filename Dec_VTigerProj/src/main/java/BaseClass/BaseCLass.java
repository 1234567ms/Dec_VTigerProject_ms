package BaseClass;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.xml.XmlTest;

import genericUtility.FileUTility;

public class BaseCLass {
	public WebDriver driver=null;
	
	@BeforeClass
	public void beforeClass(XmlTest test) throws IOException {
		System.out.println("befr class");
		//browser value code--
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
	
	@AfterClass
	public void afterClass() {
		driver.quit();
	}

}
