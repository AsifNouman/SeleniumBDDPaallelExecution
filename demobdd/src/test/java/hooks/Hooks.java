package hooks;


import driver.DriverManager;
import io.cucumber.java.Scenario;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import utils.ExcelUtils;
import utils.ScreenshotUtils;
import utils.TestManager;
import utils.ExtentReportUtils;

public class Hooks {

    @Before
    public void setUp(Scenario scenaio) throws Exception{

        DriverManager.initilizeDriver();

        String userName = ExcelUtils.getData("User Cred", 1, 0);

        String password = ExcelUtils.getData("User Cred", 1, 1);

        TestManager.setData("username", userName);

        TestManager.setData("password", password);

        ExtentReportUtils.setUpReport();

        ExtentReportUtils.createTest(scenaio.getName());

    }

    @After
    public void tearDown(Scenario scenario) throws Exception{

        if(scenario.isFailed()){

            byte [] screenshot =ScreenshotUtils.captureScreenshot();

            scenario.attach(screenshot, "image/png", scenario.getName());

            String path = ScreenshotUtils.saveScreenshot(scenario.getName());

            ExtentReportUtils.getTest().addScreenCaptureFromPath(path);

        }

        System.out.println("Thread Id : " +Thread.currentThread().threadId());

        DriverManager.quitDriver();

        TestManager.clearThread();
    }

}
