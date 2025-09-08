package NestorGonzalez.NestorGonzalez;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.epam.healenium.SelfHealingDriver;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;





public class ReportManager {
    private static ExtentReports extent;
    private static List<ExtentTest> extentTestList = new ArrayList<>();
    public static String dir = System.getProperty("user.dir");
    static int a = 0;
    public static WebDriver driver;

    public static void startsReport(String filename) {
            System.out.println("Test Case Report started");
            String reportpath = Thread.currentThread().getContextClassLoader().getResource(filename).getPath();
            System.out.println("report Path: " + reportpath); // Add this line for debugging
            //System.out.println(dir + "\\src\\main\\resources\\Extent_Report\\index.html");
            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(reportpath);
            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
    }

    public static void startReport() {
        String reportpath = Thread.currentThread().getContextClassLoader().getResource("Extent_Report/index.html").getPath();
        System.out.println("report Path: " + reportpath); // Add this line for debugging
        //System.out.println(dir + "\\src\\main\\resources\\Extent_Report\\index.html");
        ExtentSparkReporter htmlReporter = new ExtentSparkReporter(reportpath);
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
    }

    public static void createTest(String testName) {
        ExtentTest extentTest = extent.createTest(testName);
        extentTestList.add(extentTest);
    }

    public static void logStep(String message) {
        getCurrentTest().info(message);
    }

    public static void logValidation(String message, boolean status) {
        if (status) {
            getCurrentTest().pass(message);
        } else {
            getCurrentTest().fail(message);
        }
    }

    public static void logFailure(String message) {
        getCurrentTest().fail(message);

    }


    public static void logPass(String message) {
        getCurrentTest().pass(message);
    }

    public static void flushReport() {

            extent.flush();

    }

    public static void flushReport2(String reportpath) {

            extent.flush();
          // driver.close();
        //ReportManager.logPass("Driver got close");
        }


    static ExtentTest getCurrentTest() {
        return extentTestList.get(extentTestList.size() - 1);
    }

    public static void captureScreenshotS(String logType, String info) throws IOException {
       // WebDriver driver = VolpayLogin.driver;

        if (driver instanceof TakesScreenshot) {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileInputStream fileInputStreamReader = new FileInputStream(srcFile);
            byte[] bytes = new byte[(int) srcFile.length()];
            fileInputStreamReader.read(bytes);
            String encodedImage = new String(Base64.encodeBase64(bytes), "UTF-8");

            switch (logType) {
                case "PASS":
                    if (info == null) {
                        logPass("<img src='data:image/png;base64," + encodedImage + "' height='400'/>");
                    } else {
                        logPass(info + "<br><img src='data:image/png;base64," + encodedImage + "' height='400'/>");
                    }
                    break;
                case "FAIL":
                    if (info == null) {
                        logFailure("<img src='data:image/png;base64," + encodedImage + "' height='400'/>");
                    } else {
                        logFailure(info + "<br><img src='data:image/png;base64," + encodedImage + "' height='400'/>");
                    }
                    break;
                case "INFO":
                    if (info == null) {
                        logStep("<img src='data:image/png;base64," + encodedImage + "' height='400'/>");
                    } else {
                        logStep(info + "<br><img src='data:image/png;base64," + encodedImage + "' height='400'/>");
                    }
                    break;
            }
        } else {
            System.out.println("Driver does not support taking screenshots.");
        }
    }
    public static void captureScreenshot(String logType, String info) {
        WebDriver delegate = ((SelfHealingDriver) driver).getDelegate();
            try {
                System.out.println("Taking screenshot...");
                File srcFile = ((TakesScreenshot) delegate).getScreenshotAs(OutputType.FILE);
                byte[] fileContent = FileUtils.readFileToByteArray(srcFile);
                String encodedImage = Base64.encodeBase64String(fileContent);

                String imageHTML = "<img src='data:image/png;base64," + encodedImage + "' height='400'/>";

                switch (logType) {
                    case "PASS":
                        logPass(info == null ? imageHTML : info + "<br>" + imageHTML);
                        break;
                    case "FAIL":
                        logFailure(info == null ? imageHTML : info + "<br>" + imageHTML);
                        break;
                    case "INFO":
                        logStep(info == null ? imageHTML : info + "<br>" + imageHTML);
                        break;
                    default:
                        System.out.println("Invalid log type.");
                }
            } catch (IOException e) {
                System.out.println("Error while capturing screenshot: " + e.getMessage());
            }
        }


}
