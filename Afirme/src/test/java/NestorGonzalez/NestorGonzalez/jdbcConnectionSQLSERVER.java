package NestorGonzalez.NestorGonzalez;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class jdbcConnectionSQLSERVER {

	//WebDriver driver;
	@Test
	public void oracleDBconecction() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String serverName = "200.200.200.193"; // o la IP de tu servidor
        String port = "1433";
        String database = "RBSIMVP3QA-NEW";
        String user = "rbsimvp3qadbusr";
        String password = "CHGpass123";
		
		
		String connectionUrl = "jdbc:sqlserver://" + serverName + ":" + port + ";databaseName=" + database + ";encrypt=true;trustServerCertificate=true";

        try (Connection connection = DriverManager.getConnection(connectionUrl, user, password)) {
            System.out.println("✅ Conexión exitosa a SQL Server");

            // Prueba: consultar una tabla
            Statement stmt = connection.createStatement();
            int rowsAffected = stmt.executeUpdate(
            	    "UPDATE VOLPAYCONFIGURATION SET VALUE = 'DJ,HM,AZ,UK,AU' WHERE NAME = 'EMBARGOED_COUNTRY_CODE';"
            	);
            	System.out.println("✔️ Filas actualizadas: " + rowsAffected);


        } catch (Exception e) {
            System.out.println("❌ Error al conectar a SQL Server");
            e.printStackTrace();
        }
    }
		
		
	

}
