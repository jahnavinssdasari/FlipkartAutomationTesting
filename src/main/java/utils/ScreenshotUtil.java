package utils;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {
    public static String capture(WebDriver driver, String testName) {
        try {
            String dir = System.getProperty("user.dir") + "/reports/screenshots/";
            new File(dir).mkdirs(); // ensure folder exists
            String path = dir + testName + ".png";
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(path));
            return path;
        } catch (Exception e) {
            return null;
        }
   
}

}

 


 