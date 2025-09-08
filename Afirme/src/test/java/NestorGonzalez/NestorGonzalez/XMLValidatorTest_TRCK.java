package NestorGonzalez.NestorGonzalez;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.testng.annotations.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class XMLValidatorTest_TRCK {
	
	
	String trck = BeneficiaryNameTestModified.name;
	
	@Test
	public void validatexml() {
		try {
            // Ruta del archivo XML
			File xmlFile = new File("C:/Users/nesto/Downloads/147981_VPE000000000000000000000213501 (1).txt");
			//File xmlFile = new File("C:/Users/nesto/Downloads/" + trck);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el valor de <Cd> dentro de <Rsn>
            NodeList nodeList = document.getElementsByTagName("Cd");
           

            // Comprobar si encontramos el valor
            if (nodeList.getLength() > 0) {
                // Obtener el primer nodo <Cd>
                Node cdNode = nodeList.item(0);

                // Extraer el valor de <Cd>
                String actualCd = cdNode.getTextContent();

                // Valor esperado
                String expectedCd = "BE01";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("The value of <Cd> is correct: " + actualCd);
                } else {
                    System.out.println("The value of <Cd> is incorrect. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("No <Cd> tag was found in the XML.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	}


