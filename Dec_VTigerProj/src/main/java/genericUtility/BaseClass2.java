package genericUtility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass2 {
@BeforeClass(alwaysRun = true)
public void bcConfig() {
	System.out.println("before class");
}
@AfterClass(alwaysRun = true)
public void acConfig() {
	System.out.println("After class");
}
}
