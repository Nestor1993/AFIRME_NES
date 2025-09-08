package NestorGonzalez.NestorGonzalez;

import java.io.*;
import java.nio.file.*;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class XMLCleanerTest_Updated{
	

	@Test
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
            
            // Mostrar el contenido limpio (opcional)
            System.out.println("New xml after trimmin the LAU: ");
           
            
            // Guardar el contenido corregido en un nuevo archivo
            Files.write(Paths.get("C:\\Users\\nesto\\Downloads\\" + flnm), xmlContent.getBytes());
            
            System.out.println("File has been modified and successfully saved.");
            
            Thread.sleep(3000);
            
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
