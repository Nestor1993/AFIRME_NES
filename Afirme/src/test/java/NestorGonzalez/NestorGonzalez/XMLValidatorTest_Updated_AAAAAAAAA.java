package NestorGonzalez.NestorGonzalez;
import org.testng.annotations.Test;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.xml.transform.*;
import javax.xml.transform.dom.*;
import javax.xml.transform.stream.*;

public class XMLValidatorTest_Updated_AAAAAAAAA {
	
public static String fixedvaluedb;
	

	@Test
	public void oracleDBconecction() throws SQLException {
		// TODO Auto-generated method stub
		// WebDriver driver =BeneficiaryNameTestModified.driver;

		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";

		Connection con = DriverManager.getConnection(url, usrname, pwd);

		Statement s = con.createStatement();

		ResultSet rs = s.executeQuery("SELECT * FROM OTPDATA WHERE USERID ='N'");

		if (rs.next()) {

			String instrd = rs.getString("value");
            int newValue = Integer.parseInt(instrd) + 1;
            fixedvaluedb = String.format("%04d", newValue);
            
		}

		

		

		ResultSet update = s.executeQuery("UPDATE OTPDATA SET VALUE = '" + fixedvaluedb + "' WHERE USERID ='N'");
		ResultSet rss = s.executeQuery("SELECT * FROM OTPDATA WHERE USERID ='N'");
		
		System.out.println("valor rss"+rss);
		System.out.println("valor " + fixedvaluedb);
		
				
		

	}

	@Test(dependsOnMethods = {"oracleDBconecction"})
	public void pacs008Mejorado() {
		
		
		String instuetr = fixedvaluedb;
		
		
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_BAJO.xml");

            // Crear un objeto DocumentBuilderFactory para analizar el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Cargar el archivo XML
            Document document = builder.parse(xmlFile);

            // Normalizar el documento para manejar bien los espacios en blanco
            document.getDocumentElement().normalize();

            // Modificar los valores de los tags (por ejemplo, modificar el ID y la cantidad de la primera transacción)
            NodeList transactionList = document.getElementsByTagName("PmtId");

            // Modificar la primera transacción
            Node firstTransaction = transactionList.item(0); // Primera transacción
            
            
            // Cambiar el valor de <InstrId>
            NodeList idList = ((Element) firstTransaction).getElementsByTagName("InstrId");
            idList.item(0).setTextContent("AFIRME250132"+instuetr);  // Nuevo valor para el <InstrId>

            // Cambiar el valor de <UETR>
            NodeList amountList = ((Element) firstTransaction).getElementsByTagName("UETR");
            amountList.item(0).setTextContent("b6900002-626d-4023-af21-20250132"+instuetr);  // Nuevo valor para <UETR>

            // Guardar los cambios en el mismo archivo XML
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(document);

            // Crear un StreamResult para guardar el archivo modificado
            StreamResult result = new StreamResult(new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_BAJO.xml"));
            transformer.transform(source, result);

            System.out.println("El archivo XML ha sido modificado exitosamente.");
            
           

        } catch (Exception e) {
            e.printStackTrace();
        }
    } 
	
	@Test(dependsOnMethods = {"oracleDBconecction"})
	public void pacs008GreyList() {
		
		
		String instuetr = fixedvaluedb;
		
		
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_LISTAGRIS.xml");

            // Crear un objeto DocumentBuilderFactory para analizar el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Cargar el archivo XML
            Document document = builder.parse(xmlFile);

            // Normalizar el documento para manejar bien los espacios en blanco
            document.getDocumentElement().normalize();

            // Modificar los valores de los tags (por ejemplo, modificar el ID y la cantidad de la primera transacción)
            NodeList transactionList = document.getElementsByTagName("pacs:PmtId");

            // Modificar la primera transacción
            Node firstTransaction = transactionList.item(0); // Primera transacción
            
            
            // Cambiar el valor de <InstrId>
            NodeList idList = ((Element) firstTransaction).getElementsByTagName("pacs:InstrId");
            idList.item(0).setTextContent("AFIRME250132"+instuetr);  // Nuevo valor para el <InstrId>

            // Cambiar el valor de <UETR>
            NodeList amountList = ((Element) firstTransaction).getElementsByTagName("pacs:UETR");
            amountList.item(0).setTextContent("b6900002-626d-4023-af21-20250132"+instuetr);  // Nuevo valor para <UETR>

            // Guardar los cambios en el mismo archivo XML
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(document);

            // Crear un StreamResult para guardar el archivo modificado
            StreamResult result = new StreamResult(new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_LISTAGRIS.xml"));
            transformer.transform(source, result);

            System.out.println("El archivo XML ha sido modificado exitosamente.");
            
           

        } catch (Exception e) {
            e.printStackTrace();
        }
    } 
	
	@Test(dependsOnMethods = {"oracleDBconecction"})
	public void pacs008BlackList() {
		
		
		String instuetr = fixedvaluedb;
		
		
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/pac008_8_BlackList.xml");

            // Crear un objeto DocumentBuilderFactory para analizar el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Cargar el archivo XML
            Document document = builder.parse(xmlFile);

            // Normalizar el documento para manejar bien los espacios en blanco
            document.getDocumentElement().normalize();

            // Modificar los valores de los tags (por ejemplo, modificar el ID y la cantidad de la primera transacción)
            NodeList transactionList = document.getElementsByTagName("pacs:PmtId");

            // Modificar la primera transacción
            Node firstTransaction = transactionList.item(0); // Primera transacción
            
            
            // Cambiar el valor de <InstrId>
            NodeList idList = ((Element) firstTransaction).getElementsByTagName("pacs:InstrId");
            idList.item(0).setTextContent("AFIRME250132"+instuetr);  // Nuevo valor para el <InstrId>

            // Cambiar el valor de <UETR>
            NodeList amountList = ((Element) firstTransaction).getElementsByTagName("pacs:UETR");
            amountList.item(0).setTextContent("b6900002-626d-4023-af21-20250132"+instuetr);  // Nuevo valor para <UETR>

            // Guardar los cambios en el mismo archivo XML
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(document);

            // Crear un StreamResult para guardar el archivo modificado
            StreamResult result = new StreamResult(new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/pac008_8_BlackList.xml"));
            transformer.transform(source, result);

            System.out.println("El archivo XML ha sido modificado exitosamente.");
            
           

        } catch (Exception e) {
            e.printStackTrace();
        }
    } 
	
	@Test(dependsOnMethods = {"oracleDBconecction"})
	public void pacs008SenderEur() {
		
		
		String instuetr = fixedvaluedb;
		
		
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_SENDER_EUR.xml");

            // Crear un objeto DocumentBuilderFactory para analizar el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Cargar el archivo XML
            Document document = builder.parse(xmlFile);

            // Normalizar el documento para manejar bien los espacios en blanco
            document.getDocumentElement().normalize();

            // Modificar los valores de los tags (por ejemplo, modificar el ID y la cantidad de la primera transacción)
            NodeList transactionList = document.getElementsByTagName("PmtId");

            // Modificar la primera transacción
            Node firstTransaction = transactionList.item(0); // Primera transacción
            
            
            // Cambiar el valor de <InstrId>
            NodeList idList = ((Element) firstTransaction).getElementsByTagName("InstrId");
            idList.item(0).setTextContent("AFIRME250132"+instuetr);  // Nuevo valor para el <InstrId>

            // Cambiar el valor de <UETR>
            NodeList amountList = ((Element) firstTransaction).getElementsByTagName("UETR");
            amountList.item(0).setTextContent("b6900002-626d-4023-af21-20250132"+instuetr);  // Nuevo valor para <UETR>

            // Guardar los cambios en el mismo archivo XML
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(document);

            // Crear un StreamResult para guardar el archivo modificado
            StreamResult result = new StreamResult(new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_SENDER_EUR.xml"));
            transformer.transform(source, result);

            System.out.println("El archivo XML ha sido modificado exitosamente.");
            
           

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test(dependsOnMethods = {"oracleDBconecction"})
	public void pacs008ClabeAccount() {
		
		
		String instuetr = fixedvaluedb;
		
		
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_CLABE.xml");

            // Crear un objeto DocumentBuilderFactory para analizar el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Cargar el archivo XML
            Document document = builder.parse(xmlFile);

            // Normalizar el documento para manejar bien los espacios en blanco
            document.getDocumentElement().normalize();

            // Modificar los valores de los tags (por ejemplo, modificar el ID y la cantidad de la primera transacción)
            NodeList transactionList = document.getElementsByTagName("PmtId");

            // Modificar la primera transacción
            Node firstTransaction = transactionList.item(0); // Primera transacción
            
            
            // Cambiar el valor de <InstrId>
            NodeList idList = ((Element) firstTransaction).getElementsByTagName("InstrId");
            idList.item(0).setTextContent("AFIRME250132"+instuetr);  // Nuevo valor para el <InstrId>

            // Cambiar el valor de <UETR>
            NodeList amountList = ((Element) firstTransaction).getElementsByTagName("UETR");
            amountList.item(0).setTextContent("b6900002-626d-4023-af21-20250132"+instuetr);  // Nuevo valor para <UETR>

            // Guardar los cambios en el mismo archivo XML
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(document);

            // Crear un StreamResult para guardar el archivo modificado
            StreamResult result = new StreamResult(new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_CLABE.xml"));
            transformer.transform(source, result);

            System.out.println("El archivo XML ha sido modificado exitosamente.");
            
           

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test(dependsOnMethods = {"oracleDBconecction"})
	public void pacs008SenderMX() {
		
		
		String instuetr = fixedvaluedb;
		
		
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_SENDER.xml");

            // Crear un objeto DocumentBuilderFactory para analizar el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Cargar el archivo XML
            Document document = builder.parse(xmlFile);

            // Normalizar el documento para manejar bien los espacios en blanco
            document.getDocumentElement().normalize();

            // Modificar los valores de los tags (por ejemplo, modificar el ID y la cantidad de la primera transacción)
            NodeList transactionList = document.getElementsByTagName("PmtId");

            // Modificar la primera transacción
            Node firstTransaction = transactionList.item(0); // Primera transacción
            
            
            // Cambiar el valor de <InstrId>
            NodeList idList = ((Element) firstTransaction).getElementsByTagName("InstrId");
            idList.item(0).setTextContent("AFIRME250132"+instuetr);  // Nuevo valor para el <InstrId>

            // Cambiar el valor de <UETR>
            NodeList amountList = ((Element) firstTransaction).getElementsByTagName("UETR");
            amountList.item(0).setTextContent("b6900002-626d-4023-af21-20250132"+instuetr);  // Nuevo valor para <UETR>

            // Guardar los cambios en el mismo archivo XML
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(document);

            // Crear un StreamResult para guardar el archivo modificado
            StreamResult result = new StreamResult(new File("C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_SENDER.xml"));
            transformer.transform(source, result);

            System.out.println("El archivo XML ha sido modificado exitosamente.");
            
           

        } catch (Exception e) {
            e.printStackTrace();
        }
    } 
	
	
	
	@Test(dependsOnMethods = {"pacs008Mejorado"})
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
            idList.item(0).setTextContent("b6900002-626d-4023-af21-20250132"+instuetr);  // Nuevo valor para el <InstrId>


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
