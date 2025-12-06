package listenerdemo;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerTest implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("TestCase Name" + result.getName() + " is started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("TestCase Name" + result.getName() + " is passed");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("TestCase Name" + result.getName() + " is failed");
		TakesScreenshot driver = null;
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination=new File(System.getProperty("user.dir")+"/ScreenShotFolder/image.jpg");
        
		try {
			FileUtils.copyFile(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("TestCase Name" + result.getName() + "is skipped");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("All testcases ready for run...");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("All testcases are completed...");

	}

}
