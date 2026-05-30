package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;;

public class ExtentReportUtils {

    static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    static ExtentReports extent;

    public static void setUpReport(){

        ExtentSparkReporter sparkeport = new ExtentSparkReporter("ExtentReport.html");

        extent = new ExtentReports();

        extent.attachReporter(sparkeport);

    }

    public static ExtentTest createTest(String scenarioName){

        ExtentTest extentTest = extent.createTest(scenarioName);

        test.set(extentTest);

        return test.get();

    }

    public static ExtentTest getTest(){
        return test.get();
    }

}
