package tests;

import Utils.ConfigReader;
import Utils.DriverFactory;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class BasicTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        String browser = ConfigReader.getProperty("browser");
        String baseUrl = ConfigReader.getProperty("baseUrl");
        //int implicitWait = Integer.parseInt(ConfigReader.getProperty("implicitWait"));

        driver = DriverFactory.createDriver(browser);  // 👈 Clean call
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }


@AfterClass
   public void tearDown(){
        driver.quit();
    }
}
