package extensions;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.junit.jupiter.api.extension.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import report.ExtentReportManager;
import report.ExtentTestManager;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentReportExtension implements BeforeTestExecutionCallback, AfterTestExecutionCallback, AfterAllCallback {
    private static ExtentTest extentTest;
    private String testName;

    @Override
    public void beforeTestExecution(ExtensionContext context){
        testName = context.getDisplayName().replaceAll("[^a-zA-Z0-9]", "_");
        extentTest = ExtentReportManager.getExtent().createTest(testName);
        ExtentTestManager.setTest(extentTest);
    }

//    @Override
//    public void afterTestExecution(ExtensionContext context) throws Exception {
//        if (context.getExecutionException().isPresent()) {
//
//            String cause = context.getExecutionException().get().getMessage();
//            extentTest.fail(cause);
//
//            String timestamp = LocalDateTime.now()
//                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
//
//            String screenshotPath =
//                    "./target/ExtentReport/screenshots/"
//                            + context.getTestMethod().get().getName()
//                            + "_" + timestamp + ".png";
//
//            String relativePath =
//                    "./screenshots/"
//                            + context.getTestMethod().get().getName()
//                            + "_" + timestamp + ".png";
//
//            // צילום מסך ישירות מ־WebDriver
//            TakesScreenshot ts = (TakesScreenshot) driver;
//            File src = ts.getScreenshotAs(OutputType.FILE);
//            File dest = new File(screenshotPath);
//            FileUtils.copyFile(src, dest);
//
//            extentTest.fail(
//                    MediaEntityBuilder
//                            .createScreenCaptureFromPath(relativePath)
//                            .build()
//            );
//        }
//    }

    @Override
    public void afterTestExecution(ExtensionContext context){
        if (context.getExecutionException().isPresent()){
            extentTest.fail(context.getExecutionException().get().getMessage());
//            // צילום מסך???
//            String cause = context.getExecutionException().get().getMessage();
//            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
//            String screenshotPath = "./target/ExtentReport/screenshots/" + context.getTestMethod().get().getName() + timestamp + ".png";
//            String relativePath = "./screenshots/" + context.getTestMethod().get().getName() + timestamp + ".png";
//            boolean isTakeScreenshot = ScreenshotUtils.takeScreenshot(DriverFactory.getDriver(), screenshotPath);
//            if (isTakeScreenshot)
//                extentTest.fail(cause,
//                        MediaEntityBuilder.createScreenCaptureFromPath(relativePath).build());
//            else {
//                extentTest.fail("tet fail but can't take screenshot");
//                extentTest.fail(cause);
//            }
        }
    }

    @Override
    public void afterAll(ExtensionContext context){
        ExtentReportManager.getExtent().flush();
    }
}
