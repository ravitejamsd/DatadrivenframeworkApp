package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.InputStream;
import java.util.Properties;

public class BaseTest {

    public WebDriver driver;
    public Properties prop;

    public void setup() throws Exception {

        prop = new Properties();

        InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties");
        if (input == null) {
            throw new RuntimeException("config.properties not found in classpath!");
        }
        prop.load(input);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(prop.getProperty("url"));
    }

    public void teardown() {
        driver.quit();
    }
}
