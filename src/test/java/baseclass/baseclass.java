package baseclass;

import org.bouncycastle.oer.its.ieee1609dot2.basetypes.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class baseclass {
    public WebDriver driver;
    
    @BeforeClass
    public void setup() {
        ChromeOptions options = new ChromeOptions();

        // Ignore certificate errors
       /* options.addArguments("--ignore-certificate-errors");
        options.addArguments("--allow-insecure-localhost");
        options.addArguments("--disable-web-security");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage"); */

        // Optional: Headless if you're running in CI
        // options.addArguments("--headless=new");

         
        driver = new ChromeDriver(options);
        driver.get("https://demowebshop.tricentis.com");
        driver.manage().timeouts().pageLoadTimeout(java.time.Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
    }

    /*@AfterMethod
    public void tearDown() {
        driver.quit();
    }*/
}
