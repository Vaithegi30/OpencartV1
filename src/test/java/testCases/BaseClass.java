package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import java.net.URL;
import org.apache.logging.log4j.LogManager; // log4j
import org.apache.logging.log4j.Logger; // log4j

public class BaseClass
{
	public Logger logger; // log4j
	public static WebDriver driver;
	public Properties p;
	
	@Parameters({"os", "br"})
	@BeforeClass(groups= {"Sanity","Regression","All"})
public void setup(String os ,String br) throws IOException
{
		//reading data from config.properties file
		FileReader file = new FileReader("C:\\Users\\Dell\\eclipse-workspace\\OpencartV1\\src\\test\\resources\\config.properties");
		p = new Properties();
		p.load(file);
		
		
	logger = LogManager.getLogger(this.getClass()); // this.getclass() -- to get the class dynamically for all test cases
	//os for remote connection through selenium grid
	if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
	{
		DesiredCapabilities cap = new DesiredCapabilities();
		if(os.equalsIgnoreCase("windows"))
		{
			cap.setPlatform(Platform.WIN10);
		}
		else if(os.equalsIgnoreCase("mac"))
		{
			cap.setPlatform(Platform.MAC);
		}
		else {
			System.out.println("No matching os");
			return;
		}
		//browser for remote connection through selenium grid
		switch (br.toLowerCase()) {
		case "chrome":
			cap.setBrowserName("chrome");
			break;
		case "edge":
			cap.setBrowserName("MicrosoftEdge");
			break;
		
		default:
			System.out.println("no matching broser");
			return;
		}
		driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap);	
	}

	// local 
	if(p.getProperty("execution_env").equalsIgnoreCase("local"))
	{
	switch(br.toLowerCase())
	{
	
	case "chrome" : 
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Dell\\eclipse-workspace\\OpencartV1\\Driver\\chromedriver.exe");
		driver = new ChromeDriver(); 
	break;
	case "edge" :
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Dell\\eclipse-workspace\\OpencartV1\\Driver\\chromedriver.exe");
		driver = new EdgeDriver(); 
	break;
	case "firefox" : 
		driver = new FirefoxDriver(); 
		break;
	default: System.out.println(" Invalid browser name ");
	return; // return from switch if invalid browser is there
	
	}
	}
	//System.setProperty("webdriver.chrome.driver", "C:\\Users\\Dell\\eclipse-workspace\\OpencartV1\\Driver\\chromedriver.exe");
	
	driver.manage().deleteAllCookies();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.get(p.getProperty("appurl")); // loading appurl from config.properties
	driver.manage().window().maximize();
}
	@AfterClass(groups= {"Sanity","Regression","All"})
public void teardown()
{
	driver.quit();
}
	public String randomString()
	//RandomStringUtils this class in commons.lang library which will generate automatic char numerals
	{ 
		String generatedstring =RandomStringUtils.randomAlphabetic(10);
		return generatedstring;
	}
	public String randomnumeric()
	{ 
		String generatednumeric =RandomStringUtils.randomNumeric(10);
		return generatednumeric;
	}
	public String randomalphanumeric()
	{
		String generatedalphanumeric=randomString()+randomnumeric();
		return generatedalphanumeric;
	}
	public String capturescreen(String tname) throws IOException
	{
		String timestamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot tc = (TakesScreenshot)driver;
		File sourcefile=tc.getScreenshotAs(OutputType.FILE);
		
		String targetfilepath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timestamp + ".png";
		File targetfile = new File(targetfilepath);
		FileUtils.copyFile(sourcefile, targetfile);
		
		return targetfilepath;
		
	}
}
