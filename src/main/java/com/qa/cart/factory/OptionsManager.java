package com.qa.cart.factory;

import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.impl.ReusableLogEventFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class OptionsManager {
	
	
	private WebDriver driver;
	private ChromeOptions co;
	private EdgeOptions eo;
	private FirefoxOptions fo;
	private Properties prop;
	
	private static final Logger log = LogManager.getLogger(OptionsManager.class);
	
	public OptionsManager(Properties prop) {
		this.prop= prop;
	}
	
	public ChromeOptions getChromeOptions() {
		co= new ChromeOptions();
		if(Boolean.parseBoolean(prop.getProperty("headless"))) {
			log.info("Lanuch the automation script chrome browser in headless mode");
			co.addArguments("--headless");
		}
		if(Boolean.parseBoolean(prop.getProperty("incognito"))) {
			log.info("Lanuch the automation script chrome browser in incognito mode");
			co.addArguments("--incognito");
		}
		return co;
		
	}
	public EdgeOptions getEdgeOptions() {
		eo= new EdgeOptions();
		if(Boolean.parseBoolean(prop.getProperty("headless"))) {
			log.info("Lanuch the automation script edge browser in headless mode");
			eo.addArguments("--headless");
		}
		if(Boolean.parseBoolean(prop.getProperty("incognito"))) {
			log.info("Lanuch the automation script edge browser in incognito mode");
			eo.addArguments("--incognito");
		}
		return eo;
	}
	
	public FirefoxOptions getFireFoxOptions() {
		fo = new FirefoxOptions();
		if(Boolean.parseBoolean(prop.getProperty("headless"))) {
			log.info("Lanuch the automation script firefox browser in headless mode");
			fo.addArguments("--headless");
		}
		if(Boolean.parseBoolean(prop.getProperty("incognito"))) {
			log.info("Lanuch the automation script firefox browser in headless mode");
			fo.addArguments("--incognito");
		}
		return fo;
	}
    
}
