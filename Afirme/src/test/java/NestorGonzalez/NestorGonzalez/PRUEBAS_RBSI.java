package NestorGonzalez.NestorGonzalez;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PRUEBAS_RBSI {
	
	int i;
	int b = 10;
	

	@Test
	public void prueba() throws InterruptedException {
		
		ChromeOptions co = new ChromeOptions();
		co.setAcceptInsecureCerts(true);
		WebDriver driver = new ChromeDriver(co);
		System.out.println("abriendo el navegador");
		driver.get("https://10.10.11.91:9443/VolPayUI/#/");
	
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(20));
		Actions a = new Actions(driver);
		driver.manage().window().maximize();
		//js.executeScript("document.body.style.zoom='80%'");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.id("username")).sendKeys("automationuser2");
		driver.findElement(By.id("password")).sendKeys("admin@123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//button[contains(@class, 'form-select') and @aria-label='--Select Payment System--']")).click();
		
        Thread.sleep(3000);
        List<WebElement> options = driver.findElements(By.xpath("//div[@class='dropdown-item']"));
        for (int i = 1; i < options.size(); i++) {
            System.out.println(options.get(i).getText());
            if (options.get(1).getText().equalsIgnoreCase("INWARD") && options.get(2).getText().equalsIgnoreCase("INTERNAL CUSTOMER PAYMENT")
                    && options.get(3).getText().equalsIgnoreCase("ELECTRONIC") && options.get(4).getText().equalsIgnoreCase("MANUAL")) {

                System.out.println("good");
            }
          
        }
        driver.findElement(By.xpath("//button[@id='refresh']//fa-icon[@class='ng-fa-icon fs-6']")).click();
        driver.findElement(By.xpath("//button[contains(@class, 'form-select') and @aria-label='--Select Payment System--']")).click();
		
        Thread.sleep(3000);
        List<WebElement> option = driver.findElements(By.xpath("//div[@class='dropdown-item']"));
        for (int n = 1; n < option.size(); n++) {
            if (option.get(n).getText().equalsIgnoreCase("ELECTRONIC")) {
            	option.get(n).click();
                Thread.sleep(3000);
                break;

            }
        }
        String spr = driver.findElement(By.xpath("//div[@id='newWidget0']")).getText();
        System.out.println(spr);
        //Assert.assertEquals(spr, "REPAIR");
        if(spr.equalsIgnoreCase("REPAIR")){
            System.out.println("ESTA EN EL IF THE REPAIR");
            
        }else{
        	System.out.println("NO FUNCIONA");
        }
        
        List<WebElement> wg = driver.findElements(By.xpath("//div[@class='widgetStatusName']"));
        
        for(int q = 1; q<wg.size(); q++) {
        	System.out.println(wg.get(q).getText());
        	
        }
        
        List<String> valoresEsperados = List.of(
        	    "REPAIR", "VERIFICATION_REQUIRED", "BLOCKED", "FX_REQUIRED",
        	    "MORE_DETAILS", "BUSINESSFAILURE_FX", "COMPLETED", "DELIVERY_FAILURE"
        	    
        	);

        	List<String> valoresReales = new ArrayList<>();
        	for (WebElement element : wg) {
        	    valoresReales.add(element.getText().trim());
        	}

        	if (valoresReales.containsAll(valoresEsperados)) {
        	    System.out.println("✅ Todos los valores esperados están presentes.");
        	} else {
        	    System.out.println("❌ Faltan algunos valores.");
        	    
        	    // Mostrar los que faltan (opcional)
        	    for (String esperado : valoresEsperados) {
        	        if (!valoresReales.contains(esperado)) {
        	            System.out.println("Falta: " + esperado);
        	        }
        	    }
        	}
        	
        	driver.findElement(By.xpath("//div[@id='newWidget0']")).click();
        	Thread.sleep(3000);
        	
        	js.executeScript("window.scrollBy(0,500)");

             
            String fin = driver.findElement(By.xpath("//span[@class='highlight me-2']")).getText();
            while (true){
                String in = driver.findElement(By.xpath("//span[@class='highlight']")).getText();
                if(in.equals(fin)){
                    break;
                }
                WebElement Element = driver.findElement(By.xpath("//tr[@id='table_row_" + b + "']"));
                js.executeScript("arguments[0].scrollIntoView();", Element);
                Thread.sleep(1500);
                b+=10;
            }
            List<WebElement> verificationStatus = driver.findElements(By.xpath("//td[10]"));
            System.out.println(verificationStatus.size() + " +++++++++++++++++++++++++++++++++++++++++++++++++++++");
            if (verificationStatus.size() > 0) {
                boolean allValid = true;
                for (int s = 1; s < verificationStatus.size(); s++) {
                    String val = verificationStatus.get(s).getText();
                    if (!val.equalsIgnoreCase("REPAIR")) {
                        allValid = false;
                        break;
                    }
                }
                if (allValid) {
                    System.out.println("FUNCIONO ++++++++++++++++++++++++++++++++");
                } else {
                	System.out.println("FALOOOO ++++++++++++++++++++++++++++++++");
                }
            } else {
            	System.out.println("SIN PAGOSS ++++++++++++++++++++++++++++++++");
            }
            b=10;
            
            List<WebElement> col = driver.findElements(By.xpath("//th"));
            List<String> colRealValues = new ArrayList<>();
            for(WebElement th : col){
                String collum = th.getText().trim();
                if(!collum.isEmpty()){
                    colRealValues.add(collum);
                }
            }
            List<String> colexpectedValues = List.of(
                    "VolPay ID", "Value Date", "Debtor Account Number", "Debtor Name",
                    "Debit Amount", "Debit Currency", "GBP Equivalent", "Credit Amount", "Credit Currency", "Payment Status",
                    "Queue", "Received Date", "Select"
            );
            if(colRealValues.equals(colexpectedValues)){
            	//ReportManager.logPass("PERFECTO +++");
                System.out.println("CORRECTO +++++++++++++++++++++++++++++++++++++++++++++++++");
            }else{
                System.out.println("INCORRCTO +++++++++++++++++++++++++++++++++++++++++++++++");
            }

	}
}
