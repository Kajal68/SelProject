package Utilities;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;

public class ExtentHtmlReporter extends TestListenerAdapter implements ITestListener {

    private ExtentReports extentReports;
    protected ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
        ExtentSparkReporter reporter = new ExtentSparkReporter("./target/ExtentReports.html");
        reporter.config().setDocumentTitle("DemoWebShop");
        reporter.config().setReportName("Functional Test Results");
        reporter.config().setTheme(Theme.DARK);
        extentReports = new ExtentReports();
        extentReports.attachReporter(reporter);
        extentReports.setSystemInfo("Application Name", "Demo Web Shop App");
        extentReports.setSystemInfo("Environment", "QA");
        extentReports.setSystemInfo("Browser","Chrome");
        extentReports.setSystemInfo("User Name", "Kajal Pagare");
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = extentReports.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, MarkupHelper.createLabel(result.getName() + " Test Passed", ExtentColor.GREEN));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() + " Test Failed", ExtentColor.RED));
        test.fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, MarkupHelper.createLabel(result.getName() + " Test Skipped", ExtentColor.YELLOW));
    }

    @Override
    public void onFinish(ITestContext context) {
        extentReports.flush();
    }
}