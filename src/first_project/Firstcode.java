package first_project;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;



import dev.failsafe.internal.util.Assert;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class Firstcode {

	//private static Assert assert1;

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		 WebDriver driver = new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		 
		// Assert.assertEquals("Hello","Hello")
		 
		 
		 
//		 // ** Searching in table
//			driver.get("https://rahulshettyacademy.com/greenkart/#/offers");
//
//			driver.findElement(By.id("search-field")).sendKeys("Rice");
//
//			List<WebElement> veggies = driver.findElements(By.xpath("//tr/td[1]"));
//
//			// 1 results
//
//			List<WebElement> filteredList = veggies.stream().filter(veggie -> veggie.getText().contains("Rice")).
//
//					collect(Collectors.toList());
//
//			// 1 result
//
//			//org.testng.Assert.assertEquals(veggies.size(), filteredList.size());	
//			Assert.assertEquals(veggies.size(), filteredList.size());
		 
		 
		 
//		 // ** Sorting, Paginations using streams **
//		 driver.get("https://rahulshettyacademy.com/greenkart/#/offers");
//
//		// click on column
//		driver.findElement(By.xpath("//tr/th[1]")).click();
//
//		// capture all webelements into list
//		List<WebElement> elementsList = driver.findElements(By.xpath("//tr/td[1]"));
//
//		// capture text of all webelements into new(original) list
//		List<String> originalList = elementsList.stream().map(s -> s.getText()).collect(Collectors.toList());
//
//		// sort on the original list of step 3 -> sorted list
//		List<String> sortedList = originalList.stream().sorted().collect(Collectors.toList());
//
//		// compare original list vs sorted list
//		//Assert.assertTrue(originalList.equals(sortedList));
//		
//
//		List<String> price;
//
//		// scan the name column with getText ->Beans->print the price of the Rice
//
//		do
//
//		{
//
//			List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));
//
//			price = rows.stream().filter(s -> s.getText().contains("Rice"))
//
//					.map(s -> getPriceVeggie(s)).collect(Collectors.toList());
//
//			price.forEach(a -> System.out.println(a));
//
//			if (price.size() < 1)
//
//			{
//
//				driver.findElement(By.cssSelector("[aria-label='Next']")).click();
//
//			}
//
//		} while (price.size() < 1);
//
//	}
//
//
//
//		private static String getPriceVeggie(WebElement s) {
//
//		
//
//		String pricevalue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
//
//
//
//		return pricevalue;
		 
		 
//		 // ** Broken Links and Soft Assertion 
//		
//         //Step 1 - IS to get all urls tied up to the links using Selenium
//         //  Java methods will call URL's and gets you the status code
//         //if status code >400 then that url is not working-> link which tied to url is broken
//         //a[href*="soapui"]'
//
//         driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//
//        
//      List<WebElement> links=   driver.findElements(By.cssSelector("li[class='gf-li'] a"));
//      SoftAssert a =new SoftAssert();
//
//     
//
//      for(WebElement link : links)
//
//      {
//
//          String url= link.getAttribute("href");
//      
//
//          HttpURLConnection   conn= (HttpURLConnection)new URL(url).openConnection();
//          conn.setRequestMethod("HEAD");
//          conn.connect();
//          int respCode = conn.getResponseCode();
//          System.out.println(respCode);
//          a.assertTrue(respCode<400, "The link with Text"+link.getText()+" is broken with code" +respCode);
//
//     
//      }
//
//      a.assertAll();
      
      
		
		
//		// ** Maximize window, Delete cookies, Take screenshot
//		driver.manage().window().maximize();
//		driver.manage().deleteAllCookies();
//		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(src,new File("C:\\Users\\FR662QB\\Screenshot.png"));
		
		
//		// ** AcceptInsecureLinks (URL)
//		ChromeOptions options = new ChromeOptions();
//		options.setAcceptInsecureCerts(true);
//		WebDriver driver = new ChromeDriver(options);
//		driver.get("htttps://expired.badssl.com/");	
//		System.out.println(driver.getTitle());
		
//		// ** Limiting scope within one page
//		//1. Give me the count of links on the page.
//				//2. Count of footer section-
//				
//				driver.get("http://qaclickacademy.com/practice.php");
//				
//				System.out.println(driver.findElements(By.tagName("a")).size());
//				WebElement footerdriver=driver.findElement(By.id("gf-BIG"));// Limiting webdriver scope
//				System.out.println(footerdriver.findElements(By.tagName("a")).size());
//				
//				//3-
//				WebElement coloumndriver=footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
//				System.out.println(coloumndriver.findElements(By.tagName("a")).size());
//				
//				//4- click on each link in the coloumn and check if the pages are opening-
//				for(int i=1;i<coloumndriver.findElements(By.tagName("a")).size();i++)
//				{
//					
//					String clickonlinkTab=Keys.chord(Keys.CONTROL,Keys.ENTER);
//					
//					coloumndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinkTab);
//					Thread.sleep(5000L);
//					
//				}// opens all the tabs
//				Set<String> abc=driver.getWindowHandles();//4
//				Iterator<String> it=abc.iterator();
//				
//				while(it.hasNext())
//				{
//					
//				   driver.switchTo().window(it.next());
//				   System.out.println(driver.getTitle());
//				
//				}
					
					
				
		
		
		
//		// ** WindowHandles
//		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
//
//		driver.findElement(By.cssSelector(".blinkingText")).click();
//		Set<String> windows = driver.getWindowHandles(); // [parentid,childid,subchildId]
//		Iterator<String> it = windows.iterator();
//		String parentId = it.next();
//		String childId = it.next();
//		driver.switchTo().window(childId);
//		System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
//		driver.findElement(By.cssSelector(".im-para.red")).getText();
//		String emailId = driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
//		driver.switchTo().window(parentId);
//		driver.findElement(By.id("username")).sendKeys(emailId);

		
		
//		// ** Adding items to cart example
//		String[] itemsNeeded= {"Cucumber","Brocolli","Beetroot"};
//		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
//		Thread.sleep(3000);
//	
//		int j=0;
//		List<WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
//		for(int i=0;i<products.size();i++)
//		{
//		//Brocolli - 1 Kg
//		//Brocolli,    1 kg
//
//		String[] name=products.get(i).getText().split("-");
//		String formattedName=name[0].trim();
//		//format it to get actual vegetable name
//
//		//convert array into array list for easy search
//		//  check whether name you extracted is present in arrayList or not-
//		List itemsNeededList = Arrays.asList(itemsNeeded);
//		if(itemsNeededList.contains(formattedName))
//		{
//		j++;
//
//		//click on Add to cart
//		driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
//		if(j==itemsNeeded.length)
//		{
//		break;
//		}
//		}
//
//		}

		




		// ** Alerts
//		String text="Praveen";
//		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//
//		driver.findElement(By.id("name")).sendKeys(text);
//		driver.findElement(By.cssSelector("[id='alertbtn']")).click();
//		System.out.println(driver.switchTo().alert().getText());
//		driver.switchTo().alert().accept();
//		driver.findElement(By.id("confirmbtn")).click();
//		System.out.println(driver.switchTo().alert().getText());
//        driver.switchTo().alert().dismiss();
		

		// Assertions
		 
		 

		// ** Check boxes
//		driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).click();
//		System.out.println(driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).isSelected());
//		//To count the no fo check boxes present on page
//		System.out.println(driver.findElement(By.cssSelector("input[type='checkbox']")).getSize());
//		

		// ** Auto suggestive dropdown with css selector
		driver.findElement(By.id("autosuggest")).sendKeys("ind");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		for( WebElement option : options) {
			if(option.getText().equalsIgnoreCase("India")) {
				option.click();
				break;
			}
		}

//		// **Dynamic dropdown with indexes and parent child relationship
//		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
//		driver.findElement(By.xpath("//a[@value='BLR']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
//		//driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click(); //index
//		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR']//a[@value='MAA']")).click()	;// parent child	
//		

//		// Passengers dropdown
//		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
//		driver.findElement(By.id("divpaxinfo")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		for(int i=1; i<5; i++) {
//			driver.findElement(By.id("hrefIncAdt")).click();
//		}
//		int i = 1;
//		while(i<5) {
//			driver.findElement(By.id("hrefIncAdt")).click();
//			i++;
//		}
//		driver.findElement(By.id("btnclosepaxoption")).click();
//		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

		// static dropdown with select
//		WebElement StaticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));	
//		Select dropdown = new Select(StaticDropdown);
//		dropdown.selectByIndex(3);
//		System.out.println(dropdown.getFirstSelectedOption().getText());
//		dropdown.selectByValue("INR");
//		System.out.println(dropdown.getFirstSelectedOption().getText());
		
	

		// ** Locators
//		driver.get("https://rahulshettyacademy.com/locatorspractice/");
//		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
//		driver.findElement(By.name("inputPassword")).sendKeys("hello123");
//		driver.findElement(By.className("signInBtn")).click();
//		//System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
//		driver.findElement(By.linkText("Forgot your password?")).click();
//		Thread.sleep(1000);//
//		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");
//		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("john@rsa.com");
//		driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
//		driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("john@gmail.com");
//		driver.findElement(By.xpath("//form/input[3]")).sendKeys("9864353253");
//		driver.findElement(By.cssSelector(".reset-pwd-btn")).click(); //For class
//		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
//		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul"); For id
//		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
//		driver.findElement(By.id("chkboxOne")).click();
//		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
		
		//Siblings and child to parent
//		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//		driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText();
//		driver.findElement(By.xpath("//header/div/button[1]/parent::div/button[2]")).getText()
		
		// ** WindowActivities
//		driver.manage().window().maximize();
//		driver.get("http://google.com");
//		driver.navigate().to("https://rahulshettyacademy.com");
//		driver.navigate().back();
//		driver.navigate().forward();

	}

}
