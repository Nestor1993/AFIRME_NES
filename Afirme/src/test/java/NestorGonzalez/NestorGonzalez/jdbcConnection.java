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

public class jdbcConnection {

	//WebDriver driver;
	@Test
	public void oracleDBconecction() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 50 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/A' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
		ResultSet rs =  s.executeQuery("SELECT * FROM MATCHRANGES");
		while(rs.next())
		{
			
			String Col1 = rs.getString(1);
			String col2 = rs.getString(2);
			String col3 = rs.getString(3);
			System.out.println("Column 3: " + col3);
			
			
		}
		
		
	}

}
