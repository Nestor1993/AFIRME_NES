package NestorGonzalez.NestorGonzalez;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InnactiveAccountTest {

	public static String name;
	public static String name2;
	public static WebDriver driver;
	

	@Test
	public String InnactiveAccoutn() throws InterruptedException, IOException {

		SendACKTest ack = new SendACKTest();
		ChromeOptions co = new ChromeOptions();
		
		driver = BeneficiaryNameTestModified.driver;
	    //co.addArguments("--headless");
		co.setAcceptInsecureCerts(true);
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(20));
		Actions a = new Actions(driver);
		js.executeScript("document.body.style.zoom='80%'");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
		
		driver.findElement(By.xpath("//a[@title='All Payments']")).click();
		
		for (int i = 0; i<=5; i ++ ) 
		{
			driver.findElement(By.xpath("//div[@class='btn-group'][2]")).click();
			Thread.sleep(2000);
		}
		
		driver.findElement(By.xpath("//a[@title='All Payments']")).click();
		driver.findElement(By.xpath("//div[@ng-repeat='allpayments in items']")).click();
		//Thread.sleep(5000);
		
		///////////////////// VALIDAR EL ESTATUS DEL PAGO PARA EL INACCTIVO SOLO ESTE CODIGO //////////////////////////
		
		Thread.sleep(1000);
		String sts1 = driver.findElement(By.xpath("//span[@tooltip='Payment Status']")).getText();
		Assert.assertEquals(sts1, "WAIT_FOR_APPROVAL_MOC");
		System.out.println("\033[32mInacctive/Dormant payment status: \033[0m" + "\033[32m"+sts1+"\033[0m");
		
		////////////////////////////////////////////////////////////////////////// 
		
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
		String pacs004msj = instrid + "_" + pmtid + " (1)" + ".txt";
		System.out.println(trck);
		System.out.println(pacs004msj);
		BeneficiaryNameTestModified.name = trck;
		BeneficiaryNameTestModified.name2 = pacs004msj;
		//File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		//FileUtils.copyFile(src, new File("C:\\Users\\nesto\\Downloads\\prueba.png"));
		return trck;
		
		//driver.findElement(By.xpath("//button[@class='btn btn-sm pull-right ng-scope'][1]")).click();
	}
	
	@Test(dependsOnMethods = {"beneNameValidation"})
	public void cleanXML() throws InterruptedException, IOException {
		
		
		String flnm = BeneficiaryNameTestModified.name;
		
        // Ruta del archivo XML descargado
    	 String filePath = "C:\\Users\\nesto\\Downloads\\" + flnm;
        
        try {
            // Leer el contenido del archivo XML
            String xmlContent = new String(Files.readAllBytes(Paths.get(filePath)));
            
            // Eliminar los primeros 31 caracteres
            if (xmlContent.length() > 31) {
                xmlContent = xmlContent.substring(32);  // Eliminar los primeros 31 caracteres
            } else {
                System.out.println("El contenido es más corto que 32 caracteres.");
                return;  // Si el contenido es más corto que 31 caracteres, no se puede eliminar
            }
            
           
            // Guardar el contenido corregido en un nuevo archivo
            Files.write(Paths.get("C:\\Users\\nesto\\Downloads\\" + flnm), xmlContent.getBytes());
            
            System.out.println("LAU has been successfully trimmed and the file has been successfully saved.");
            
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	@Test(dependsOnMethods = {"cleanXML"})
	public void cleanXMLPacs004() throws InterruptedException, IOException {
		
		
		String flnm = BeneficiaryNameTestModified.name2;
		
        // Ruta del archivo XML descargado
    	 String filePath = "C:\\Users\\nesto\\Downloads\\" + flnm;
        
        try {
            // Leer el contenido del archivo XML
            String xmlContent = new String(Files.readAllBytes(Paths.get(filePath)));
            
            // Eliminar los primeros 31 caracteres
            if (xmlContent.length() > 31) {
                xmlContent = xmlContent.substring(32);  // Eliminar los primeros 31 caracteres
            } else {
                System.out.println("El contenido es más corto que 32 caracteres.");
                return;  // Si el contenido es más corto que 31 caracteres, no se puede eliminar
            }
            
           
            // Guardar el contenido corregido en un nuevo archivo
            Files.write(Paths.get("C:\\Users\\nesto\\Downloads\\" + flnm), xmlContent.getBytes());
            
            System.out.println("LAU has been successfully trimmed and the file has been successfully saved.");
            
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
