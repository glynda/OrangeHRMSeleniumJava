package base;

import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import org.testng.ITestResult;
import org.testng.Reporter;

public class BaseTest {	  
    protected WebDriver driver;
    protected Logger log;

    @Parameters({ "browser" })
    @BeforeMethod(alwaysRun = true)
    public void openBrowser(Method method, @Optional("chrome") String browser) {
        String className = method.getDeclaringClass().getSimpleName();
        log = LogManager.getLogger(method.getDeclaringClass());
        log.info("Running " + className + "." + method.getName() + " in " + browser);


        driver = switch (browser.toLowerCase()) {
            case "edge" -> new EdgeDriver();
            case "firefox" -> new FirefoxDriver();
            default -> {
                if (!browser.equalsIgnoreCase("chrome")) {
                    log.warn("Unsupported browser '" + browser + "'; running tests in chrome.");
                }
                yield new ChromeDriver();
            }
        };
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                captureScreenshot(result);
            }
            driver.quit();
            log.info("Browser is closed.");
        }
    }

    protected void captureScreenshot(ITestResult result) {
        if (!(driver instanceof TakesScreenshot)) {
            log.warn("Driver does not support screenshots.");
            return;
        }

        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
            String testName = result.getMethod().getMethodName();
            String fileName = testName + "-" + timestamp + ".png";
            Path reportDirectory = Paths.get("target", "surefire-reports", "screenshots");
            Files.createDirectories(reportDirectory);
            Path screenshotPath = reportDirectory.resolve(fileName);

            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.write(screenshotPath, screenshot);

            String relativePath = "screenshots/" + fileName;
            String html = "<a href=\"" + relativePath + "\" target=\"_blank\">"
                    + "<img src=\"" + relativePath + "\" alt=\"Screenshot for " + testName
                    + "\" style=\"max-width:900px;border:1px solid #ccc\" /></a>";
            Reporter.log(html, true);
            log.info("Failure screenshot saved: " + screenshotPath);
        } catch (Exception e) {
            log.error("Could not capture failure screenshot.", e);
        }
    }
}


