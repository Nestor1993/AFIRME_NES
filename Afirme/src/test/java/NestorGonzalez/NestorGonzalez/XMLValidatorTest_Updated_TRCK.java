package NestorGonzalez.NestorGonzalez;

import static org.testng.Assert.fail;

import java.io.File;
import java.io.IOException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class XMLValidatorTest_Updated_TRCK {
	
	
	
	
	
	@Test
	public void validatexml() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for BeneName validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for BeneName validation. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for BeneName validation. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
	public void validatexmlClosedAcc() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "AC07";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for Closed Account: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for Closed Account. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for Closed Account. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Test
	public void validatexmlControlledAcc() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "AC06";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for Controlled Account: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for Controlled Account. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for Controlled Account. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Test
	public void validatexmlSiezedAcc() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "AC06";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for Seized Account: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for Seized Account. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for Seized Account. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Test
	public void validatexmlNoDebitsAcc() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "AC06";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for NoDebits Account: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for NoDebits Account. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for NoDebits Account. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Test
	public void validatexmlInnactiveAcc() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "AC06";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for Innactive Account: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for Innactive Account. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for Innactive Account. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
	public void validatexmlDormantAcc() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "AC06";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for Dormant Account: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for Dormant Account. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for Dormant Account. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Test
	public void validatexmlGreyList() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "RR04";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for GreyList Validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for GreyList Validation. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for GreyList Validation. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Test
	public void validatexmlInvalidAcc() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "AC01";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for Invalid Account: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for Invalid Account. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for Invalid Account. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Test
	public void validatexmlFirstTransaction() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "RR04";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for FirstTransaction: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for FirstTransaction. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for FirstTransaction. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Test
	public void validatexmlBranch866() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "RR04";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for Branch866: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for Branch866. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for Branch866. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Test
	public void validatexmlRecentlyOpen() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "RR04";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for RecentlyOpen: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for RecentlyOpen. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for RecentlyOpen. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
	public void validatexmlABA() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "AGNT";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for ABA Code: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for ABA Code. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for RecentlyOpen. ABA Code: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
	public void validatexmlSenderMX() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "NOCM";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for Sender MX: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for Sender MX. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for RecentlyOpen. Sender MX: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
	public void validatexmlSenderEur() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "CURR";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for Sender EUR Validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for Sender EUR Validation. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for Sender EUR Validation. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
	public void validatexmlClabeAccount() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "AC01";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for ClabeAccount Validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for ClabeAccount Validation. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for ClabeAccount Validation. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
	public void validatexmlBalckList() throws InterruptedException, IOException {
		
		
		String mdified = BeneficiaryNameTestModified.name;
		
		
		try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/" + mdified);
            //System.out.println(xmlFile);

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
                String expectedCd = "RR04";

                // Validar el valor
                if (actualCd.equals(expectedCd)) {
                    System.out.println("\033[32mThe value of <Cd> in the Track001 is correct for BlackList: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                } else {
                    System.out.println("\033[31mThe value of <Cd> is incorrect for BlackList. Expected: " + expectedCd + ", Found: \033[0m" + actualCd);
                    Assert.fail("The value of <Cd> is incorrect for BlackList. Expected: " + expectedCd + ", Found: " + actualCd);
                }
            } else {
                System.out.println("\033[31mNo <Cd> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
}


