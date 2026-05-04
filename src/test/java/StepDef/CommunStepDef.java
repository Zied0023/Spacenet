package StepDef;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import Helper.Config;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

public class CommunStepDef {
	@After
	public void tearDown(Scenario sc) {
		File screenShotSource = ((TakesScreenshot)Config.driver).getScreenshotAs(OutputType.FILE); 
		String x = sc.getName();
		File screenshotdestination = new File("C:\\Users\\DELL\\eclipse-workspace\\Spacenet\\src\\test\\resources\\"+x+".png");
		try {
			FileUtils.copyFile(screenShotSource,screenshotdestination);
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
