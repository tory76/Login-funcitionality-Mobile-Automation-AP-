package Utility;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;
import java.util.concurrent.TimeUnit;

public class Hooks {

    public static AndroidDriver driver;

    public static AndroidDriver Setup() throws Exception{
        DesiredCapabilities  dc = new DesiredCapabilities();

        dc.setCapability("appium:deviceName", "Vivo");
        dc.setCapability("platformName", "Android");  // platformName stays without appium:
        dc.setCapability("appium:automationName", "UiAutomator2");
        dc.setCapability("appium:platformVersion", "14");
        URL url = new URL("http://127.0.0.1:4723");
        driver = new AndroidDriver(url, dc);
        return driver;
    }
}
