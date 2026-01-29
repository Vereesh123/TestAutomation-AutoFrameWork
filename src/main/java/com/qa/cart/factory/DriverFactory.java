package com.qa.cart.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.cart.exceptions.FrameworkExceptions;
import com.qa.cart.utils.AppConstants;




public class DriverFactory {
	
	private WebDriver driver;
	private Properties prop;
	private static ThreadLocal<WebDriver>tlDriver = new ThreadLocal<WebDriver>();
	private static final Logger log = LogManager.getLogger(DriverFactory.class);
	public OptionsManager optionManager;
	public WebDriver initDriver(Properties prop) {
		optionManager = new OptionsManager(prop);
		String browser=prop.getProperty("browser");
		System.out.println("BrowserName Is:" +browser);
		switch (browser.toLowerCase().trim()) {
		case "chrome":
			//System.out.println("Run Automation Script in chrome browser");
			log.info("Run Automation Script in chrome browser");
			//driver = new ChromeDriver();
			tlDriver.set(new ChromeDriver(optionManager.getChromeOptions()));
		   break;
		case "edge":
			//System.out.println("Run Automation Script in edge browser");
			log.info("Run Automation Script in edge browser");
			//driver = new EdgeDriver();
			tlDriver.set(new EdgeDriver(optionManager.getEdgeOptions()));
		   break;
		case "firefox":
			//System.out.println("Run Automation Script in firefox browser");
			log.info("Run Automation Script in firefox browser");
			//driver = new FirefoxDriver();
			tlDriver.set(new FirefoxDriver(optionManager.getFireFoxOptions()));
		   break;
		case "safari":
			//System.out.println("Run Automation Script in safari browser");
			log.info("Run Automation Script in safari browser");
			//driver = new SafariDriver();
			tlDriver.set(new SafariDriver());
		   break;

		default:
			
			//System.out.println(AppConstants.INVALID_WEBDRIVER);
			log.error(AppConstants.INVALID_WEBDRIVER);
			throw new FrameworkExceptions(AppConstants.INVALID_WEBDRIVER);

			//break;
		}
		getDriver().manage().deleteAllCookies();
		getDriver().manage().window().maximize();
		getDriver().get(prop.getProperty("url"));
		return getDriver();
		
		
	}
	
	public Properties initProp() {
		prop = new Properties();
		FileInputStream fp = null;
		  String envName=System.getProperty("env");
		
		//FileInputStream fp;
		try {
			
			if(envName == null) {
				log.info("NO Env is given hence running test case on default:" +envName);
				fp = new FileInputStream("src/test/resources/config/config.properties");
			}
			
			else {
				switch (envName.toLowerCase().trim()) {
				case "dev":
					log.info("Env is given hence running the test case on :" +envName+ " env");
				     fp = new FileInputStream("src/test/resources/config/config_dev.properties");	
				break;
				
				case "uat":
					log.info("Env is given hence running the test case on :" +envName+ " env");
				     fp = new FileInputStream("src/test/resources/config/config_uat.properties");
				    break;
				case "prod":
					log.info("Env is given hence running the test case on :" +envName+ " env");
				     fp = new FileInputStream("src/test/resources/config/config_prod.properties");
				     break;
				default :
				 log.error("Wrong Env name is passed:" +envName);
				 throw new FrameworkExceptions("Invalid ENV PASSED====");
				}
			}
			prop.load(fp);
			}
		catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return prop;
	}
	
	public static WebDriver getDriver() {
		return tlDriver.get();
	}
	
	public static File addScreenShotAsFile() {
		File file=((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.FILE);
		return file;
	}
	
	
	
	
	
}
