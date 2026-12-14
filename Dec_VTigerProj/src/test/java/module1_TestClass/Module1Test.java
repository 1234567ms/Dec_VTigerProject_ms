package module1_TestClass;

import org.testng.annotations.Test;

public class Module1Test {
@Test(groups = "regression")
public void t1() {
	System.out.println("test1");
}
@Test(groups = "regression")
public void t2() {
	System.out.println("test2");
}
@Test(groups = "regression")
public void t3() {
	System.out.println("test3");
}
}
