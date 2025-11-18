package Tutorial.TestNg;

import org.testng.annotations.Test;

public class Testpriority {
	@Test (priority = -2)
	public void m1()
	{
		System.out.println("Method 1");
	}
	
	@Test (priority = -1)
	public void m4()
	{
		System.out.println("Method 4");
	}
	
	@Test (priority = 0)
	public void m3()
	{
		System.out.println("Method 3");
	}
	
	@Test (priority = 1)
	public void m5()
	{
		System.out.println("Method 5");
	}
	
	@Test (priority = 2)
	public void m2()
	{
		System.out.println("Method 2");
	}



}
