package NestorGonzalez.NestorGonzalez;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class prueba {
	
	public static String name;
	public static WebDriver driver;
	public static WebDriverWait w;
	public static JavascriptExecutor js;
	public static Actions a;
	
	@Test
	public String beneNameValidation() throws InterruptedException, IOException {
		
		SendACKTest ack = new SendACKTest();
			
		
		
		driver.findElement(By.xpath("//a[@title='All Payments']")).click();
		String sts2 = driver.findElement(By.xpath("//div[@class='cursorPointer']//div[2]//div//ul[1]//li[3]"))
				.getText();
		System.out.println("Payment status: " + sts2);
		Assert.assertEquals(sts2, "WAIT_FOR_APPROVAL_MO_BN");
		

		if (sts2.equalsIgnoreCase("WAIT_FOR_APPROVAL_MO_BN")) {
			driver.findElement(By.xpath("//div[@ng-repeat='allpayments in items']")).click();
			
			;
		} else {
			System.out.println("no entro al if");
		}
		
		driver.findElement(By.xpath("//button[@class='btn btn-sm pull-right ng-scope'][1]")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='ng-scope']")));
		driver.findElement(By.xpath("//div[@ng-repeat='allpayments in items']")).click();
		String stsmsg = driver.findElement(By.xpath("//pre[@class='ng-binding ng-scope']")).getText();
		js.executeScript("window.scrollBy(0,500)");
		driver.findElement(By.xpath("//a[@class='targetcls31']")).click();
		String pacs004 = driver.findElement(By.xpath("//*[@id=\"tab3\"]/tbody/tr[2]/td[3]")).getText();
		System.out.println("pacs004 status: " + pacs004);
		Assert.assertEquals(pacs004, "PACS004_OUT (PENDING)");
		ack.SendAck();
		js.executeScript("window.scrollBy(0,-500)");
		
		for (int i = 0; i<=5; i ++)
		{
			driver.findElement(By.xpath("//button[@class='btn btn-sm pull-right']")).click();
			Thread.sleep(3000);
		}
		
		js.executeScript("window.scrollBy(0,500)");
		driver.findElement(By.xpath("//a[@class='targetcls31']")).click();
		String pacs004_2 = driver.findElement(By.xpath("//*[@id=\"tab3\"]/tbody/tr[2]/td[3]")).getText();
		System.out.println("pacs004 status: " + pacs004_2);
		Assert.assertEquals(pacs004_2, "PACS004_OUT (COMPLETED)");
		String pmtsts = driver.findElement(By.xpath("//span[@class='caption-subject bold ng-binding']")).getText();
		System.out.println("the new Payment status is: " + pmtsts);
		Assert.assertEquals(pmtsts, "RETURNED");
		String trckmsj = driver.findElement(By.xpath("//*[@id=\"tab3\"]/tbody/tr[3]/td[3]")).getText();
		System.out.println("tracker001 generated: " + trckmsj);
		WebElement elemento = driver.findElement(By.xpath("//span[@class='caption-subject bold ng-binding']"));
		w.until(ExpectedConditions.textToBePresentInElement(elemento, "RETURNED"));
		System.out.println("Ready to download de tracker message");
		js.executeScript("window.scrollBy(5000,0)");
		WebElement dw = driver.findElement(By.xpath("//*[@id=\"tab3\"]/tbody/tr[3]/td[9]/span"));
		WebElement dw2 = driver.findElement(By.xpath("//*[@id=\"tab3\"]/tbody/tr[2]/td[9]/span"));
		js.executeScript("window.scrollBy(0,500)");
		a.moveToElement(dw).build().perform();	
		w.until(ExpectedConditions.elementToBeClickable(dw));
		//driver.findElement(By.xpath("//*[@id=\"tab3\"]/tbody/tr[3]/td[9]")).click();
		//driver.findElement(By.xpath("//*[@id=\"tab3\"]/tbody/tr[3]/td[9]/span")).click();
		dw.click();
		Thread.sleep(3000);
		dw2.click();
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,-500)");
		String instrid = driver.findElement(By.xpath("//a[@data-ng-click='gotoFiledetail(cData.InstructionID)']")).getText();
		String pmtid = driver.findElement(By.xpath("/html/body/div[2]/div/div[3]/div/div[2]/div[1]/div[1]/div/div/span")).getText();
		String trck = instrid + "_" + pmtid + ".txt";
		System.out.println(trck);
		ClosedAccountTest.name = trck;
		//File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		//FileUtils.copyFile(src, new File("C:\\Users\\nesto\\Downloads\\prueba.png"));
		return trck;
		
		
		
		

		///// LOG OUT ///////
		// a.moveToElement(driver.findElement(By.xpath("//li[@class='dropdown']"))).build().perform();
		// driver.findElement(By.xpath("//a[normalize-space()='Log Out']")).click();

	}

}
