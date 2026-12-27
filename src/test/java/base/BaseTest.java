package base;

import java.lang.reflect.Method;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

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
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            log.info("Browser is closed.");
        }
    }
}


