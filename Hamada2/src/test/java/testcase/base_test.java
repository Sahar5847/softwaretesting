package testcase;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;


public class base_test {
    WebDriver base_test_driver ;
    @BeforeMethod
    public void open_browser() {
        WebDriverManager.chromedriver().setup();
        base_test_driver = new ChromeDriver();
        base_test_driver.get("https://beta.workmotion.com/login");
        base_test_driver.manage().window().maximize();
     //   base_test_driver.close();

    }

    }
