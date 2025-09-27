package com.lieairecode;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import atu.testrecorder.ATUTestRecorder;
import atu.testrecorder.exceptions.ATUTestRecorderException;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestAmeni {

	private static WebDriver driver;

	private static ATUTestRecorder recorder;
	private static final String VIDEO_LOCATION = "C:\\Users\\ACER\\eclipse-workspace\\CoursSeleniumWebDriverAvancee\\target\\Videos";
	public String methodName;
	private static Properties prop;
	private static ExtentReports extent;
	private static WebDriverWait wait;
	private static com.aventstack.extentreports.ExtentTest test;

	@BeforeClass
	public String getActualDateTime() {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yy_MM_dd_HH_mm_ss");
		return dateFormat.format(new Date());
	}

	public String getvideoFileName(String methodName) {
		return "Video_" + methodName + "_" + getActualDateTime();
	}

	private void autoRecorderStart() throws ATUTestRecorderException {
		recorder = new ATUTestRecorder(VIDEO_LOCATION, getvideoFileName(methodName), false);
		recorder.start();
	}

	@BeforeTest
	public void setupbeforeTest() throws IOException, ATUTestRecorderException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/test/resources/Data1/data1.properties");
		prop.load(fis);

		new File("target/Spark").mkdirs();

		String reportName = "target/Spark/SparkReportAmeni_" + getActualDateTime() + ".html";
		ExtentSparkReporter spark = new ExtentSparkReporter(reportName);
		spark.config().setTheme(Theme.DARK); // Choix du th�me (DARK, STANDARD)
		// spark.config().setDocumentTitle("SauceDemo Test Report"); // Titre du
		// document
		spark.config().setReportName("Automated Test Suite Report"); // Nom du rapport
		spark.config().setTimeStampFormat("dd/MM/yyyy HH:mm:ss"); // Format de l'horodatage
		spark.config().setReportName("Ameni's Report"); // Remplacez par votre nom
		spark.config().setDocumentTitle("Test Case Carrefour");
		// Optional: Add a footer or header
		extent = new ExtentReports();
		extent.attachReporter(spark);

		String browser = prop.getProperty("browser");
		if (browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		} else {
			throw new IllegalArgumentException("Browser not supported: " + browser);
		}

		driver.get(prop.getProperty("baseUrl"));

		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	}

	private void autoRecorderFin() throws ATUTestRecorderException {
		if (recorder != null) {
			recorder.stop();
		}
	}

	private String getScreenshotPath(String imageName) throws IOException {
		String imageLocation = "C:\\Users\\ACER\\eclipse-workspace\\CoursSeleniumWebDriverAvancee\\target\\Screenshots\\";
		String actualImageName = imageLocation + imageName + "-ameni" + getActualDateTime() + ".png";
		File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File destFileImg = new File(actualImageName);
		FileUtils.copyFile(sourceFile, destFileImg);
		return actualImageName;
	}

	@BeforeMethod

	public void setupbeforeMethode(ITestResult result) {
		this.methodName = result.getMethod().getMethodName();
		try {
			autoRecorderStart();
		} catch (ATUTestRecorderException e) {
			e.printStackTrace();
		}
	}
	

	/*@Test(priority = 1)
	public void validLoginTest() throws IOException, ATUTestRecorderException {
		test = extent.createTest("Valid Login Test");
		
		try {
			WebElement connexion = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/main/div[1]/header/div/div[3]/div[1]/div/a/span")));
			connexion.click();
			WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));

			email.sendKeys("foulen.benfoulen@gmail.com");
			WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Password")));
			password.clear();
			password.sendKeys("Benfoulen2025*");
			WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/main/div[2]/div[2]/div/div/form/div[5]/button/span")));
			loginButton.click();
			WebElement productsPage = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Products']")));
			Assert.assertTrue(productsPage.isDisplayed(), "Products page not displayed!");
			test.pass("Logged in successfully as a standard user.");
		} catch (AssertionError e) {
			test.fail("Login failed: " + e.getMessage());
			throw e;
		}
	}
	*/
	
	@Test(priority = 2)
	public void chercherUnArticleAvecMotValid() {
		test = extent.createTest("Recherche article par mot clé valide");
		

			 
			try {
				WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_query")));
				search.clear();
				search.sendKeys("biscuit");
				WebElement searchButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/main/div[1]/header/div/div[2]/div/div/form/div[2]/span/span[3]/button")));
				searchButton.click();
				WebElement resultPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/main/div[2]/article/div[1]/div[1]/div/span[1]")));

				Assert.assertTrue(resultPage.isDisplayed(), "Products page not displayed!");			
				test.pass("la page des bisuits est affiché");
			} catch (AssertionError e) {
				test.fail("la page des biscuits ne s'affiche pas " + e.getMessage());
				throw e;
			}
	}
	
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException, ATUTestRecorderException {
		
		test.addScreenCaptureFromPath(getScreenshotPath(""));

		test.log(Status.INFO,
				"Vid�o ajout�e au rapport: <a href='" + VIDEO_LOCATION + "'>Cliquez ici pour voir la vid�o</a>");

		if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, "Test passed.");
		} else if (result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, "Test failed: " + result.getThrowable().getMessage());
		} else {
			test.log(Status.SKIP, "Test skipped.");
		}
		autoRecorderFin();
	}

	@AfterTest
	public void tearDownTest() throws ATUTestRecorderException {
	
		extent.flush();
		if (driver != null) {
			driver.quit();
		}
	}
	

}
