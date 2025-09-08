package NestorGonzalez.NestorGonzalez;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class SegundoTest extends XMLValidatorTest_Updated_AAAAAAAAA{

	@Test
	public void ackMejorado() {
		
		String instuetr = fixedvaluedb;
		
		

        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/ACK_REAL_AFIRME.xml");

            // Crear un objeto DocumentBuilderFactory para analizar el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Cargar el archivo XML
            Document document = builder.parse(xmlFile);

            // Normalizar el documento para manejar bien los espacios en blanco
            document.getDocumentElement().normalize();

            // Modificar los valores de los tags (por ejemplo, modificar el ID y la cantidad de la primera transacción)
            NodeList transactionList = document.getElementsByTagName("pacs:TxInfAndSts");

            // Modificar la primera transacción
            Node firstTransaction = transactionList.item(0); // Primera transacción
            
            
            // Cambiar el valor de <InstrId>
            NodeList idList = ((Element) firstTransaction).getElementsByTagName("pacs:OrgnlUETR");
            idList.item(0).setTextContent("b6900002-626d-4023-af21-20250131"+instuetr);  // Nuevo valor para el <InstrId>


            // Guardar los cambios en el mismo archivo XML
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(document);

            // Crear un StreamResult para guardar el archivo modificado
            StreamResult result = new StreamResult(new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/ACK_REAL_AFIRME.xml"));
            transformer.transform(source, result);

            System.out.println("El archivo XML ha sido modificado exitosamente.");
            
           

        } catch (Exception e) {
            e.printStackTrace();
        }
    } 
}
