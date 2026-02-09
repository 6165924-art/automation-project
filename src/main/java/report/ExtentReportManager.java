package report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getExtent(){
        if(extent==null)
            initReport();
        return extent;
    }

    private static void initReport(){
        ExtentSparkReporter spark = new ExtentSparkReporter("./target/ExtentReport/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    public static void flushReport(){
        if(extent!=null)
            extent.flush();
    }
}
