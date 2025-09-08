package NestorGonzalez.NestorGonzalez;

import java.io.*;
import java.nio.file.*;

import org.testng.annotations.Test;

public class XMLCleanerTest {
	
	
	@Test
	public void cleanXML() {
        // Ruta del archivo XML descargado
    	 String filePath = "C:\\Users\\nesto\\Downloads\\145222_VPE000000000000000000000211502.txt";
        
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
           // System.out.println(xmlContent);
            
            // Guardar el contenido corregido en un nuevo archivo
            Files.write(Paths.get("C:\\Users\\nesto\\Downloads\\145222_VPE000000000000000000000211502.txt"), xmlContent.getBytes());
            
            System.out.println("File has been modified and successfully saved.");
            
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
