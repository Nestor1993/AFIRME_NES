package NestorGonzalez.NestorGonzalez;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import javax.jms.TextMessage;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.TextMessage;
import org.apache.activemq.ActiveMQConnectionFactory;
import org.testng.annotations.Test;

public class SendPacs008Test {
	
	@Test
	public void pacs008() throws IOException {
		// TODO Auto-generated method stub

		String brokerURL = "tcp://localhost:61616"; // MQ URL
        String queueName = "SWIFT.MXFILEOUTPUT"; // Nombre de la cola

        Connection connection = null;
        Session session = null;

        try {
            // Crear conexión
            ConnectionFactory connectionFactory = new ActiveMQConnectionFactory(brokerURL);
            connection = connectionFactory.createConnection();
            connection.start();

            // Crear sesión
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            // Crear la cola
            Queue queue = session.createQueue(queueName);

            // Crear el productor
            MessageProducer producer = session.createProducer(queue);
            
            String filePath = "C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_BAJO.xml";

            // Crear el mensaje XML
            String xml = readXmlFromFile(filePath);
            
            TextMessage message = session.createTextMessage(xml);

            // Enviar el mensaje
            producer.send(message);
            System.out.println("Pacs008 successfully sent ");
            //System.out.println("Mensaje enviado: " + xml);

        } catch (JMSException e) {
            e.printStackTrace();
        } finally {
            try {
                if (session != null) session.close();
                if (connection != null) connection.close();
            } catch (JMSException e) {
                e.printStackTrace();
            }
			
	}
	}
	
	@Test
	public void pacs008GreyList() throws IOException {
		// TODO Auto-generated method stub

		String brokerURL = "tcp://localhost:61616"; // MQ URL
        String queueName = "SWIFT.MXFILEOUTPUT"; // Nombre de la cola

        Connection connection = null;
        Session session = null;

        try {
            // Crear conexión
            ConnectionFactory connectionFactory = new ActiveMQConnectionFactory(brokerURL);
            connection = connectionFactory.createConnection();
            connection.start();

            // Crear sesión
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            // Crear la cola
            Queue queue = session.createQueue(queueName);

            // Crear el productor
            MessageProducer producer = session.createProducer(queue);
            
            String filePath = "C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_LISTAGRIS.xml";

            // Crear el mensaje XML
            String xml = readXmlFromFile(filePath);
            
            TextMessage message = session.createTextMessage(xml);

            // Enviar el mensaje
            producer.send(message);
            System.out.println("Pacs008 successfully sent ");
            //System.out.println("Mensaje enviado: " + xml);

        } catch (JMSException e) {
            e.printStackTrace();
        } finally {
            try {
                if (session != null) session.close();
                if (connection != null) connection.close();
            } catch (JMSException e) {
                e.printStackTrace();
            }
			
	}
	}
	
	@Test
	public void pacs008SenderEur() throws IOException {
		// TODO Auto-generated method stub

		String brokerURL = "tcp://localhost:61616"; // MQ URL
        String queueName = "SWIFT.MXFILEOUTPUT"; // Nombre de la cola

        Connection connection = null;
        Session session = null;

        try {
            // Crear conexión
            ConnectionFactory connectionFactory = new ActiveMQConnectionFactory(brokerURL);
            connection = connectionFactory.createConnection();
            connection.start();

            // Crear sesión
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            // Crear la cola
            Queue queue = session.createQueue(queueName);

            // Crear el productor
            MessageProducer producer = session.createProducer(queue);
            
            String filePath = "C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_SENDER_EUR.xml";

            // Crear el mensaje XML
            String xml = readXmlFromFile(filePath);
            
            TextMessage message = session.createTextMessage(xml);

            // Enviar el mensaje
            producer.send(message);
            System.out.println("Pacs008 successfully sent ");
            //System.out.println("Mensaje enviado: " + xml);

        } catch (JMSException e) {
            e.printStackTrace();
        } finally {
            try {
                if (session != null) session.close();
                if (connection != null) connection.close();
            } catch (JMSException e) {
                e.printStackTrace();
            }
			
	}
	}
	
	@Test
	public void pacs008ClabeAccount() throws IOException {
		// TODO Auto-generated method stub

		String brokerURL = "tcp://localhost:61616"; // MQ URL
        String queueName = "SWIFT.MXFILEOUTPUT"; // Nombre de la cola

        Connection connection = null;
        Session session = null;

        try {
            // Crear conexión
            ConnectionFactory connectionFactory = new ActiveMQConnectionFactory(brokerURL);
            connection = connectionFactory.createConnection();
            connection.start();

            // Crear sesión
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            // Crear la cola
            Queue queue = session.createQueue(queueName);

            // Crear el productor
            MessageProducer producer = session.createProducer(queue);
            
            String filePath = "C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_CLABE.xml";

            // Crear el mensaje XML
            String xml = readXmlFromFile(filePath);
            
            TextMessage message = session.createTextMessage(xml);

            // Enviar el mensaje
            producer.send(message);
            System.out.println("Pacs008 successfully sent ");
            //System.out.println("Mensaje enviado: " + xml);

        } catch (JMSException e) {
            e.printStackTrace();
        } finally {
            try {
                if (session != null) session.close();
                if (connection != null) connection.close();
            } catch (JMSException e) {
                e.printStackTrace();
            }
			
	}
	}
	
	@Test
	public void pacs008BlackList() throws IOException {
		// TODO Auto-generated method stub

		String brokerURL = "tcp://localhost:61616"; // MQ URL
        String queueName = "SWIFT.MXFILEOUTPUT"; // Nombre de la cola

        Connection connection = null;
        Session session = null;

        try {
            // Crear conexión
            ConnectionFactory connectionFactory = new ActiveMQConnectionFactory(brokerURL);
            connection = connectionFactory.createConnection();
            connection.start();

            // Crear sesión
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            // Crear la cola
            Queue queue = session.createQueue(queueName);

            // Crear el productor
            MessageProducer producer = session.createProducer(queue);
            
            String filePath = "C:/Users/nesto/Documents/PROJECTS/xml_pago/pac008_8_BlackList.xml";

            // Crear el mensaje XML
            String xml = readXmlFromFile(filePath);
            
            TextMessage message = session.createTextMessage(xml);

            // Enviar el mensaje
            producer.send(message);
            System.out.println("Pacs008 successfully sent ");
            //System.out.println("Mensaje enviado: " + xml);

        } catch (JMSException e) {
            e.printStackTrace();
        } finally {
            try {
                if (session != null) session.close();
                if (connection != null) connection.close();
            } catch (JMSException e) {
                e.printStackTrace();
            }
			
	}
	}
	
	@Test
	public void senderMX() throws IOException {
		// TODO Auto-generated method stub

		String brokerURL = "tcp://localhost:61616"; // MQ URL
        String queueName = "SWIFT.MXFILEOUTPUT"; // Nombre de la cola

        Connection connection = null;
        Session session = null;

        try {
            // Crear conexión
            ConnectionFactory connectionFactory = new ActiveMQConnectionFactory(brokerURL);
            connection = connectionFactory.createConnection();
            connection.start();

            // Crear sesión
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            // Crear la cola
            Queue queue = session.createQueue(queueName);

            // Crear el productor
            MessageProducer producer = session.createProducer(queue);
            
            String filePath = "C:/Users/nesto/Documents/PROJECTS/xml_pago/PAC008_SENDER.xml";

            // Crear el mensaje XML
            String xml = readXmlFromFile(filePath);
            
            TextMessage message = session.createTextMessage(xml);

            // Enviar el mensaje
            producer.send(message);
            System.out.println("Pacs008 successfully sent ");
            //System.out.println("Mensaje enviado: " + xml);

        } catch (JMSException e) {
            e.printStackTrace();
        } finally {
            try {
                if (session != null) session.close();
                if (connection != null) connection.close();
            } catch (JMSException e) {
                e.printStackTrace();
            }
			
	}
	}

	private static String readXmlFromFile(String filePath) throws IOException {
		File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("Archivo no encontrado: " + filePath);
		
	}
        return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
}
	
}


