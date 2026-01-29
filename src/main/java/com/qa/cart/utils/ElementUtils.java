package com.qa.cart.utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.cart.exceptions.ElementExceptions;



public class ElementUtils {

	//Now using elementutils in our framwork.
	
		private WebDriver driver;
		  private Actions act;
		  
		  public ElementUtils(WebDriver driver) {
			  this.driver = driver;
			  act = new Actions(driver);
		  }
		  
			public WebElement getElement(By locator) { //or else remove the static here.
					WebElement ele = driver.findElement(locator);
				     return ele;
				}
				
		  public void doSendKeys(By locator, String value) {
			       if(value == null) {
			    	   throw new ElementExceptions("=== Invalid String value. Null not Allowed!!");
			       }
			       else {
					getElement(locator).sendKeys(value);
			       }
					
				}
		  public void doMultipleSendKeys(By locator, CharSequence... value) {
			  getElement(locator).sendKeys(value);
		  }

				
		 public void doClick(By locator) { //Common Utility for "CLICK" method.
					 getElement(locator).click();
				}
		 public  String doElementGetText(By locator) {
				String text  = getElement(locator).getText();
				return text;
			}
		 
		 public boolean isElementDisplayed(By locator) {
				try {
				getElement(locator).isDisplayed();
				return true;
				}
				catch(NoSuchElementException e) {
					System.out.println("Locators are not correct");
					e.printStackTrace();
					return false;
				}
		 }
		 
		 public boolean isElementEnabled(By locator) {
				try {
				getElement(locator).isEnabled();
				return true;
				}
				catch (NoSuchElementException e) {
					e.printStackTrace();
					System.out.println("Element is Not Interactable/Enabled on the page");
					return false;
				}
			}
		 public String getElementAttributeValue(By locator, String attName) {
				String attValue = getElement(locator).getDomAttribute(attName);
				return attValue;
				
			}
			
		public String getElementPropertyValue(By locator, String propName) {
				String prpValue = getElement(locator).getDomProperty(propName);
				return prpValue;
			}

		public  List<WebElement> getElements(By locator) { //or else remove the static here.
		    List<WebElement> elList=driver.findElements(locator);
		    return elList;
		}

		public  int getTotalElementsCount(By locator) {
		int elCount=getElements(locator).size();
		return elCount;
		}

		public  List<String> getElementsTextList(By locator) {
		List<WebElement> elTexts =getElements(locator);
		List<String> textList = new ArrayList<String>();
		for(WebElement e: elTexts) {
			String text = e.getText();
			if(text.length()!=0) {
			textList.add(text);
			}
					}
		return textList;
		}

		public boolean checkIsElementExist(By locator) { //If Only element is present on the page.
		   // int count=getElements(locator).size();
			int count = getTotalElementsCount(locator);
		    if(count == 1) {
		    	System.out.println("Element is available on the webpage 1 time!");
		    	return true;
		    }
		    else {
		    	System.out.println("ELement is not available on the webpage");
		    	return false;
		    }
		}

		public boolean checkIsElementExist(By locator, int expectedCount) { //If Only element is present on the page But if multiple elements present on the webpage..
		//int count=getElements(locator).size();
			int count = getTotalElementsCount(locator);
		if(count== expectedCount) {
			System.out.println("Element is available on the webpage" +expectedCount+ "times" +count);
			return true;
		}
		else {
			System.out.println("ELement is not available on the webpage");
			return false;
		}
		}

		public void clickSingleElementFromList(By locator, String value) {
		    List<WebElement>elText=getElements(locator);
		    for(WebElement e: elText)
			 {
				 String text = e.getText();
				 System.out.println(text);
				 if(text.equals(value)) {
					 e.click();
					 break;
				 }

		    }
		}
		//Google Auto Suggestion Click common method.
		public void doSearchAutoClickSuggestion(By searchLocator, String searchValue, By suggestionLocator, String suggestedValue) throws InterruptedException {
		    Thread.sleep(3000);
				
//				driver.findElement(searchLocator).sendKeys(searchValue);
		        doSendKeys(searchLocator, searchValue);
				Thread.sleep(3000);
				List<WebElement> suggestionList=getElements(suggestionLocator);
				
				//List<WebElement>suggestionList= driver.findElements(suggestionLocator);
				  System.out.println("Total size of the list:" +suggestionList.size());
		     for(WebElement e: suggestionList) {
		    	 String text = e.getText();
		    	if(text.equals(suggestedValue)) {
		    		e.click();
		    		break;
		    	}
		     }
			}
		//*************************SELECT CLASS METHODS DROPDOWN*********************

		public void doSelectByIndex(By locator,int index) {
//			Select sec = new Select(driver.findElement(locator)); instead of this.
			Select sec = new Select(getElement(locator));
			sec.selectByIndex(index);
		}

		public void doSelectByValue(By locator,String value) {
//			Select sec = new Select(driver.findElement(locator));
			Select sec = new Select(getElement(locator));
			sec.selectByValue(value);
		}
		public void doSelectByVisibleText(By locator,String text) {
//			Select sec = new Select(driver.findElement(locator));
			Select sec = new Select(getElement(locator));
			sec.selectByVisibleText(text);
		}

		///Common Utility:
			public  List<String> getDropDownValuesList(By locator) {
//				    Select sec = new Select(driver.findElement(locator));
				       Select sec= new Select(getElement(locator));
				         List<WebElement>optionsList= sec.getOptions();
				         List<String>textList = new ArrayList<String>();
				         
				          System.out.println("Total country are:" +(optionsList.size()));
				         for(WebElement e: optionsList) { // But someOne wants return the List of that text? how to do this.?Create one arrayList.
				        	 String text = e.getText();
				             textList.add(text);
//				        	 System.out.println(text);
				        	 }
				         return textList;
			}
			
		//Printing the size.
			public  int getDropdownOptionsCount(By locator) {
//				Select sec = new Select(driver.findElement(locator));
				Select sec= new Select(getElement(locator));
				List<WebElement>optionsList = sec.getOptions();
				      int count= optionsList.size();
				      return count;
				
			}
			public void doDeSelectByIndex(By locator,int index) {
//				Select sec = new Select(driver.findElement(locator)); instead of this.
				Select sec = new Select(getElement(locator));
				sec.selectByIndex(index);
			}
			public void doDeSelectByValue(By locator,int index) {
//				Select sec = new Select(driver.findElement(locator)); instead of this.
				Select sec = new Select(getElement(locator));
				sec.selectByIndex(index);
			}
			public void doDeSelectByVisibleText(By locator,int index) {
//				Select sec = new Select(driver.findElement(locator)); instead of this.
				Select sec = new Select(getElement(locator));
				sec.selectByIndex(index);
			}
			//IsMultiple, GetFirstSelected & AllSelected Values.
			public  void checkIsMultiple(By locator, String value) {
//				Select sec = new Select(driver.findElement(locator));
				Select sec = new Select(getElement(locator));
				if(sec.isMultiple()) {
					sec.selectByValue(value);
					sec.selectByValue(value);
					sec.selectByValue(value);
				}
				
			}
			
			public  String getFirstSelectedOption(By locator) {
//				Select sec = new Select(driver.findElement(locator));
				Select sec = new Select(getElement(locator));
				String text=sec.getFirstSelectedOption().getText();
				    return text;
			}
			
			public  List<String> getallSelectedOptions(By locator) {
//				Select sec = new Select(driver.findElement(locator));
				Select sec = new Select(getElement(locator));
				  List<WebElement>selectedList=sec.getAllSelectedOptions();
				  List<String>textList = new ArrayList<String>();
				  for(WebElement e:selectedList) {
					  String text = e.getText();
					  textList.add(text);
				  }
				  return textList;
			}
//			****************************Actions class Method******************************
			
			public  void menuSubMenuHandling(By parentMenuLocator, By childMenuLocator) { //2Levels case having parentMenu & subMenu
//				Actions act = new Actions(driver);
//				act.moveToElement(driver.findElement(parentMenuLocator)).perform();// Instead of this--
				act.moveToElement(getElement(parentMenuLocator)).perform();
//				act.click(driver.findElement(childMenuLocator)).perform();
				act.click(getElement(childMenuLocator)).perform();
			}
			
			public  void menuSubMenuHandlingLevel4(By parentMenuLocator, By subMenu1Locator, By subMenuLocator2, By subMenuLocator3) throws InterruptedException {
//			       driver.findElement(parentMenuLocator).click(); instead of this--->
				doClick(parentMenuLocator);
			         Thread.sleep(3000);
//			        Actions act = new Actions(driver); //again and again creating actions class instead of creating global level only.
			        
//			        act.moveToElement(driver.findElement(subMenu1Locator)).perform();
			        act.moveToElement(getElement(subMenu1Locator)).perform();
			           Thread.sleep(2000);
//			         act.moveToElement(driver.findElement(subMenuLocator2)).perform();
			           act.moveToElement(getElement(subMenuLocator2)).perform();
			           Thread.sleep(2000);
//			         act.moveToElement(driver.findElement(subMenuLocator3))
//			           .click(driver.findElement(subMenuLocator3))
//				          .perform();
			           act.moveToElement(getElement(subMenuLocator3))
			           .click(getElement(subMenuLocator3))
			           .perform();
			          
			          
		}
			
			 public void doActionsSendKeys(By locator, String value) {
		   	 // Actions act = new Actions(driver);
		   	  act.sendKeys(driver.findElement(locator)).perform();
		     }
		     
		     public void doActionsClick(By locator, String value) {
		   	  //Actions act = new Actions(driver);
		   	  act.click(driver.findElement(locator)).perform();
		     }
		     
		     /*
		      * Explicit Waits --> WebDriverWait --> DynamicWaits Utils.
		      */
		     public WebElement waitForElementPresence(By locator, int timeOut) {
		 		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		 		WebElement emailElementWait=wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		 		return emailElementWait;
		 	}
		 	public WebElement waitForElementVisibility(By locator, int timeOut) {
		 		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		 		WebElement emailElementWait=wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		 		return emailElementWait;
		 	}
		 	
		 	public String waitForTitleContains(String expectedValue, int timeOut) {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
				try {
			   wait.until(ExpectedConditions.titleContains(expectedValue));
				}
				catch (TimeoutException e) {
					System.out.println("Title is not correct!!");
					e.printStackTrace();
				}
				return driver.getTitle();
				
			}
			public String waitForTitleExact(String expectedValue, int timeOut) {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
				try {
			   wait.until(ExpectedConditions.titleIs(expectedValue));
				}
				catch (TimeoutException e) {
					System.out.println("Title is not correct!!");
					e.printStackTrace();
				}
				return driver.getTitle();
				
			}
			
			public String waitForURLContains(String expectedValue, int timeOut) {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
				try {
			   wait.until(ExpectedConditions.urlContains(expectedValue));
				}
				catch (TimeoutException e) {
					System.out.println("URL is not correct!!");
					e.printStackTrace();
				}
				return driver.getCurrentUrl();
				
			}
			public String waitForURLExact(String expectedValue, int timeOut) {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
				try {
			   wait.until(ExpectedConditions.urlToBe(expectedValue));
				}
				catch (TimeoutException e) {
					System.out.println("URL is not correct!!");
					e.printStackTrace();
				}
				return driver.getCurrentUrl();
				
			}
			
			public boolean waitForWindowHandles(int number,int timeOut) {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
				try {
					wait.until(ExpectedConditions.numberOfWindowsToBe(number));
					return true;
				}
				catch (TimeoutException e) {
					System.out.println("Window number is not correct!!");
					e.printStackTrace();
					return false;
				}
			}
			
			public boolean waitforFrameAndSwitchToIt(By locator, int timeOut) {
				 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
				 try {
					 wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
					 return true;
				 }
				 catch (TimeoutException e) {
					System.out.println("Iframe is not matched!!");
					e.printStackTrace();
					return false;
				 }
					
				}
			
			public List<WebElement> waitForMultiplePrsenceOfElements(By locator, int timeOut) {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
				List<WebElement>elList=wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
//		        System.out.println(elList.size());
//		        for(WebElement e:elList) {
//		        	String text = e.getText();
//		        	System.out.println(text);
//		        	 }
		        return elList;
			}
			public  List<WebElement> waitForMultipleVisibleOfElements(By locator, int timeOut) {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
				List<WebElement>elList=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
//		       // System.out.println(elList.size());
//		        for(WebElement e:elList) {
//		        	String text = e.getText();
//		        	System.out.println(text);
//		        	 }
		        return elList;
			}

}
