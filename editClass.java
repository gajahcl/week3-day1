package week3.day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class editClass {

	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeOptions opt= new  ChromeOptions();
		opt. addArguments("guest");
			
			ChromeDriver driver=new ChromeDriver(opt);
			driver.get("http://leaftaps.com/opentaps/control/main");
			driver.manage().window().maximize()	;
			driver.findElement(By.id("username")).sendKeys("DemoCSR");
			driver.findElement(By.id("password")).sendKeys("crmsfa");	
			driver.findElement(By.className("decorativeSubmit")).click();
			driver.findElement(By.linkText( "CRM/SFA")).click();
			driver.findElement(By.linkText("Leads")).click();
			driver.findElement(By.linkText("Create Lead")).click();
			driver.findElement(By.xpath("//input[@id='createLeadForm_companyName']")).sendKeys("TestLEAF1");
			driver.findElement(By.xpath("//input[@id='createLeadForm_firstName']")).sendKeys("Gaja");
			driver.findElement(By.xpath("//input[@id='createLeadForm_lastName']")).sendKeys("V");
			driver.findElement(By.xpath("//input[@name='firstNameLocal']")).sendKeys("VG");
			driver.findElement(By.id("createLeadForm_departmentName")).sendKeys("Sceince");
			driver.findElement(By.id("createLeadForm_description")).sendKeys("in science department");
			driver.findElement(By.id("createLeadForm_primaryEmail")).sendKeys("Test@GMAIL.COM");
			WebElement dropdown = driver.findElement(By.id("createLeadForm_generalCountryGeoId"));
			Select state=new Select(dropdown);
			
			state.selectByVisibleText("Argentina");
			driver.findElement(By.name("submitButton")).click();			
			driver.findElement(By.xpath("//a[text()='Edit']")).click();
			WebElement des = driver.findElement(By.xpath("//textarea[@id='updateLeadForm_description']"));
			des.clear();
		des.sendKeys("Social department");
			
			driver.findElement(By.xpath("//textarea[@id='updateLeadForm_importantNote']")).sendKeys("Social department");
			driver.findElement(By.xpath("//input[@value='Update']")).click();

	String title = driver.getTitle();
	System.out.println(title);
		driver.close();
			
			
			
	}
	

	
	
}
