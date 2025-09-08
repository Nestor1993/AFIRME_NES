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

public class SendACKTest {

	@Test
	public void SendAck() throws IOException {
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
            
            String filePath = "C:/Users/nesto/Documents/PROJECTS/xml_pago/ACK_REAL_AFIRME.xml";

            // Crear el mensaje XML
            String xml = readXmlFromFile(filePath);
            
            TextMessage message = session.createTextMessage(xml);

            // Enviar el mensaje
            producer.send(message);
            System.out.println("ACK successfully sent: ");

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


