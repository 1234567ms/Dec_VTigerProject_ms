package module1_TestClass;

import org.testng.Assert;
import org.testng.annotations.Test;

import genericUtility.BaseClass2;


public class Module2Test extends BaseClass2 {
	@Test(groups = "smoke")
	public void t4() {
		System.out.println("test4");
	}
	@Test(groups = "smoke")
	public void t5() {
		System.out.println("test5");
		System.out.println("Update testing");
		System.out.println("smoke");
	}
	@Test(groups = "regression")
	public void t6() {
		System.out.println("test6");
		//Assert.fail();
	}
}
