package NestorGonzalez.NestorGonzalez;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;

public class XMLValidatorTest_pacs004{
	
	

    @Test
    public void validatexmlBeneName() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "BE01";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for BeneName validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for BeneName validation:. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[32m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for BeneName validation:. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlBeneName2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "InconsistenWithEndCustomer";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for BeneName validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for BeneName validation:. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for BeneName validation:. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlClosedAccount() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "AC07";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for ClosedAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for ClosedAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for ClosedAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlClosedAccount2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "ClosedCreditorAccountNumber";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for ClosedAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for ClosedAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for ClosedAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlControlledAccount() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");
            
            

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "AC06";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for Controlledccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for Controlledccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for Controlledccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
    public void validatexmlControlledAccount2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "BlockedAccount";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for ControlledAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for ControlleAdccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for ControlledAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Test
    public void validatexmlSiezedAccount() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "AC06";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for SiezedAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for SiezedAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for SiezedAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlSiezedAccount2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "BlockedAccount";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for SiezedAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for SiezedAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for SiezedAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlNoDebitsAccount() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "AC06";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for NoDebitsAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for NoDebitsAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for NoDebitsAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlNoDebitsAccount2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "BlockedAccount";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for NoDebitsAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for NoDebitsAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for NoDebitsAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Test
    public void validatexmlInnactiveAccount() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "NARR";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for InnactiveAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for InnactiveAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for InnactiveAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlInnactiveAccount2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "INTERNAL POLICIES";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for InnactiveAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                        System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for InnactiveAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for InnactiveAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                    
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    @Test
    public void validatexmlDormantAccount() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "NARR";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for DormantAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for DormantAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                    	Assert.fail("The value of <Cd> in the Pacs004 is incorrect for DormantAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlDormantAccount2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "INTERNAL POLICIES";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for DormantAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for DormantAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                    	Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for DormantAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Test
    public void validatexmlGreyList() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "NARR";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for GreyList validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for GreyList. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                    	Assert.fail("The value of <Cd> in the Pacs004 is incorrect for GreyList. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlGreyList2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "INTERNAL POLICIES";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for GreyList validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for GreyList. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                    	Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for GreyList. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Test
    public void validatexmlInvalidAccount() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");
            
            

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "AC03";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for InvalidAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for InvalidAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for InvalidAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
    public void validatexmlInvalidAccount2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "InvalidCreditorAccountNumber";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for InvalidAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for InvalidAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for InvalidAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Test
    public void validatexmlFirstTransaction() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "NARR";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for FirstTransaction validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for FirstTransaction. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for FirstTransaction. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlFirstTransaction2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "INTERNAL POLICIES";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for FirstTransaction validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                        System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for FirstTransaction. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for FirstTransaction. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                    
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Test
    public void validatexmlBranch866() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "AG01";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for Branch866 validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for Branch866. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for Branch866. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlBranch8662() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "TransactionForbidden";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for Branch866 validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                        System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for Branch866. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for Branch866. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                    
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Test
    public void validatexmlRecentlyOpen() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "NARR";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for RecentlyOpen validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for RecentlyOpen. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for RecentlyOpen. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlRecentlyOpen2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "INTERNAL POLICIES";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for RecentlyOpen validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                        System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for RecentlyOpen. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for RecentlyOpen. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                    
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlAbaCode() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "RC01";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for ABA Code validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for ABA Code. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for ABA Code. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlAbaCode2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "BankIdentifierIncorrect";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for ABA Code validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                        System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for ABA Code. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for ABA Code. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                    
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlSenderEur() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "CURR";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for Sender EUR validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for Sender EUR. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                    	Assert.fail("The value of <Cd> in the Pacs004 is incorrect for Sender EUR. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlSenderEur2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "IncorrectCurrency";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for Sender EUR validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for Sender EUR. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                    	Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for Sender EUR. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlClabeAccount() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "AC03";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for ClabeAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for ClabeAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                    	Assert.fail("The value of <Cd> in the Pacs004 is incorrect for ClabeAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlClabeAccount2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "InvalidCreditorAccountNumber";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for ClabeAccount validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for ClabeAccount. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                    	Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for ClabeAccount. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlBlackList() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");
            
            

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "NARR";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for BlackList validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for BlackList. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for BlackList. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
    public void validatexmlBlackList2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "INTERNAL POLICIES";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for BlackList validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for BlackList. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for BlackList. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@Test
    public void validatexmlSenderMX() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
            File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Rsn");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "Cd");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "RR04";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <Cd> in the Pacs004 is correct for Sender MX validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                    	System.out.println("\033[31mThe value of <Cd> in the Pacs004 is incorrect for Sender MX. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <Cd> in the Pacs004 is incorrect for Sender MX. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                } else {
                    System.out.println("\033[31mNo <Cd> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Test
    public void validatexmlSenderMX2() {
    	
    	String nags = BeneficiaryNameTestModified.name2;
        try {
            // Ruta del archivo XML
        	File xmlFile = new File("C:/Users/nesto/Downloads/"+ nags);

            // Crear un DocumentBuilder para parsear el XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);  // Importante para manejar namespaces
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            // Normalizar el documento
            document.getDocumentElement().normalize();

            // Buscar el nodo <Rsn> con el namespace adecuado
            // Usamos el nombre completo del tag con el namespace, en este caso "pacs:Rsn"
            NodeList rsnNodeList = document.getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "RtrRsnInf");

            // Verificar si encontramos el nodo <Rsn>
            if (rsnNodeList.getLength() > 0) {
                Node rsnNode = rsnNodeList.item(0);  // Obtenemos el primer nodo <Rsn>
                
                // Buscar el nodo <Cd> dentro del nodo <Rsn> con el namespace adecuado
                NodeList cdNodeList = ((Element) rsnNode).getElementsByTagNameNS("urn:iso:std:iso:20022:tech:xsd:pacs.004.001.09", "AddtlInf");

                if (cdNodeList.getLength() > 0) {
                    Node cdNode = cdNodeList.item(0);  // Obtenemos el primer nodo <Cd>

                    // Extraer el valor de <Cd>
                    String actualCd = cdNode.getTextContent();

                    // Valor esperado
                    String expectedCd = "RegulatoryReason";

                    // Validar el valor
                    if (actualCd.equals(expectedCd)) {
                        System.out.println("\033[32mThe value of <AddtlInf> in the Pacs004 is correct for Sender MX validation: \033[0m" + "\033[32m"+actualCd+"\033[0m");
                    } else {
                        System.out.println("\033[31mThe value of <AddtlInf> in the Pacs004 is incorrect for Sender MX. Expected: \033[0m" + "\033[31m"+expectedCd+"\033[0m" + "\033[31m, Found: \033[0m" + "\033[31m"+actualCd+"\033[0m");
                        Assert.fail("The value of <AddtlInf> in the Pacs004 is incorrect for Sender MX. Expected: " + expectedCd +  ", Found: " + actualCd);
                    }
                    
                } else {
                    System.out.println("\033[31mNo <AddtlInf> tag was found inside <Rsn>.\033[0m");
                }
            } else {
                System.out.println("\033[31mNo <Rsn> tag was found in the XML.\033[0m");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
