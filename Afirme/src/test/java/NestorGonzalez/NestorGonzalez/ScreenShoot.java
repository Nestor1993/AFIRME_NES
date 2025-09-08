package NestorGonzalez.NestorGonzalez;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShoot {

	WebDriver driver;
	public String getScreenshoot() throws IOException {
		
		WebDriver driver = BeneficiaryNameTestModified.driver;
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty(("user.dir") + "\\reports\\" + "BN" + ".png"));
		FileUtils.copyFile(source, file);
		return System.getProperty(("user.dir") + "\\reports\\" + "BN" + ".png");

	}

}
