package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import driver.DriverManager;
import java.io.File;

public class ScreenshotUtils {

    public static byte[] captureScreenshot(){

        return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);

    }

    public static String saveScreenshot(String scenarioName) throws Exception {

        File src = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);

        String path = "screenshot" + scenarioName + "_" + Thread.currentThread().threadId() + ".png";

        File dest = new File(path);
        FileUtils.copyFile(src, dest);
        return path;
    }

}
