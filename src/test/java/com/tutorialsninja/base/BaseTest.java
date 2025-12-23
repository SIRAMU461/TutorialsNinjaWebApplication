package com.tutorialsninja.base;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    public static WebDriver driver;
    public static Properties prop;
    public  String email;
    public  String phone;
    public static String firstname;
    public static String lastname;
    public static String password;
    public static String baseurl;

    public BaseTest() {
    	
    	
        if (prop == null) {
            prop = new Properties();
            try {
                InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties");
                prop.load(input);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        
        if (firstname == null) firstname = prop.getProperty("firstname");
        if (lastname == null) lastname = prop.getProperty("lastname");
        if (password == null) password = prop.getProperty("password");
        if (baseurl == null) baseurl = prop.getProperty("baseurl");

        if (email == null)
        	email = "ramu" 
        	        + System.currentTimeMillis() 
        	        + "_" 
        	        + System.nanoTime() 
        	        + "_" 
        	        + (int)(Math.random()* 100000000000L) 
        	        + "@gmail.com";

        if (phone == null)
            phone = "9" + (long)(System.nanoTime() % 1000000000L);
    }

    // Launch browser
    public void launchBrowser() {
    	if (driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
        }
        
    }

    // Open URL
    public void openUrl(String url) {
        driver.get(url);
    }
    
 // Zoom In
    public void zoomIn(int percentage) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='" + percentage + "%'");
    }


    // Close browser
    public void WindowsClose() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
