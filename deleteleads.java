package week3.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class deleteleads {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeOptions opt= new  ChromeOptions();
		opt. addArguments("guest");
			
			ChromeDriver driver=new ChromeDriver(opt);
			driver.get("http://leaftaps.com/opentaps/control/main");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.findElement(By.id("username")).sendKeys("DemoCSR");
			driver.findElement(By.id("password")).sendKeys("crmsfa");	
			driver.findElement(By.className("decorativeSubmit")).click();
			driver.findElement(By.linkText( "CRM/SFA")).click();
			driver.findElement(By.linkText("Create Lead")).click();
			driver.findElement(By.linkText("Find Leads")).click();
			driver.findElement(By.xpath("//span[text()='Phone']")).click();
			driver.findElement(By.xpath("//input[@name='phoneNumber']")).sendKeys("1234567890");
			driver.findElement(By.xpath("//button[text()='Find Leads']")).click();
			Thread.sleep(3000);
			String text = driver.findElement(By.xpath("(//a[@class='linktext'])[4]")).getText();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[contains(@class,'x-grid3-col-partyId')]/a")).click();
			Thread.sleep(2000);;
			driver.findElement(By.xpath("//a[@class='subMenuButtonDangerous']")).click();
			Thread.sleep(3000);
			driver.findElement(By.linkText("Find Leads")).click();
			driver.findElement(By.xpath("//input[@name='id']")).sendKeys(text);
			driver.findElement(By.xpath("//button[text()='Find Leads']")).click();
			Thread.sleep(2000);
			String dis = driver.findElement(By.xpath("//div[@class='x-paging-info']")).getText();
			System.out.println(dis);
			if(dis.contains("No records to display"))
			{
				System.out.println("dis");
				
				}
			else {
				System.out.println("records found");
				
				
	}
			
			driver.close();
}
	
	
}
