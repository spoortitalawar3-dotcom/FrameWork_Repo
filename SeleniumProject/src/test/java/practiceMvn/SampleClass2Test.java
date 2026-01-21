package practiceMvn;

import org.testng.annotations.Test;

public class SampleClass2Test {
	@Test
	public void sampleTest()
	{
		System.out.println("jenkin checking");
		String url = System.getProperty("url");
		String un = System.getProperty("un");
		String pwd = System.getProperty("pwd");
		System.out.println(url);
		System.out.println(un);
		System.out.println(pwd);
	}

}
