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

public class jdbcConnectionClosedACC {

	//WebDriver driver;
	@Test
	public void oracleDBconecctionClosedAcc() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/C' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
		ResultSet rs =  s.executeQuery("SELECT * FROM MATCHRANGES");
		while(rs.next())
		{
			
			String Col1 = rs.getString(1);
			String col2 = rs.getString(2);
			String col3 = rs.getString(3);
			System.out.println("Column 3: " + col3);
			
			
		}
		
		
	}
	
	@Test
	public void oracleDBconecctionControlledAcc() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/O' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
		ResultSet rs =  s.executeQuery("SELECT * FROM MATCHRANGES");
		while(rs.next())
		{
			
			String Col1 = rs.getString(1);
			String col2 = rs.getString(2);
			String col3 = rs.getString(3);
			System.out.println("Column 3: " + col3);
			
			
		}
		
		
	}
	@Test
	public void oracleDBconecctionSiezedAcc() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/E' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
		ResultSet rs =  s.executeQuery("SELECT * FROM MATCHRANGES");
		while(rs.next())
		{
			
			String Col1 = rs.getString(1);
			String col2 = rs.getString(2);
			String col3 = rs.getString(3);
			System.out.println("Column 3: " + col3);
			
			
		}
		
		
	}
	@Test
	public void oracleDBconecctionNoDebitAcc() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/T' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
		ResultSet rs =  s.executeQuery("SELECT * FROM MATCHRANGES");
		while(rs.next())
		{
			
			String Col1 = rs.getString(1);
			String col2 = rs.getString(2);
			String col3 = rs.getString(3);
			System.out.println("Column 3: " + col3);
			
			
		}
		
		
	}
	
	@Test
	public void oracleDBconecctionInnactiveAcc() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/D' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
		ResultSet rs =  s.executeQuery("SELECT * FROM MATCHRANGES");
		while(rs.next())
		{
			
			String Col1 = rs.getString(1);
			String col2 = rs.getString(2);
			String col3 = rs.getString(3);
			System.out.println("Column 3: " + col3);
			
			
		}
		
		
	}
	@Test
	public void oracleDBconecctionActiveAcc() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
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
	@Test
	public void oracleDBconecctionInvalidAcc() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/InvalidACC' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
		ResultSet rs =  s.executeQuery("SELECT * FROM MATCHRANGES");
		while(rs.next())
		{
			
			String Col1 = rs.getString(1);
			String col2 = rs.getString(2);
			String col3 = rs.getString(3);
			System.out.println("Column 3: " + col3);
			
			
		}
		
		
		
	}
	@Test
	public void oracleDBconecctionFirstTransaction() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/A/FT' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
		ResultSet rs =  s.executeQuery("SELECT * FROM MATCHRANGES");
		while(rs.next())
		{
			
			String Col1 = rs.getString(1);
			String col2 = rs.getString(2);
			String col3 = rs.getString(3);
			System.out.println("Column 3: " + col3);
			
			
		}
		
		
		
	}
	@Test
	public void oracleDBconecctionBranch866Acc() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/866' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
		ResultSet rs =  s.executeQuery("SELECT * FROM MATCHRANGES");
		while(rs.next())
		{
			
			String Col1 = rs.getString(1);
			String col2 = rs.getString(2);
			String col3 = rs.getString(3);
			System.out.println("Column 3: " + col3);
			
			
		}
		
		
	}
	@Test
	public void oracleDBconecctionOpen() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/A/Open' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
		ResultSet rs =  s.executeQuery("SELECT * FROM MATCHRANGES");
		while(rs.next())
		{
			
			String Col1 = rs.getString(1);
			String col2 = rs.getString(2);
			String col3 = rs.getString(3);
			System.out.println("Column 3: " + col3);
			
			
		}
		
		
		
	}
	@Test
	public void oracleDBABA() throws SQLException {
		// TODO Auto-generated method stub
		//WebDriver driver =BeneficiaryNameTestModified.driver;
		
		
		String url = "jdbc:oracle:thin:@localhost:1521:XE";
		String host = "localhost";
		String port = "1521";
		String usrname = "AFIRME";
		String pwd = "Password1234";
		
		
		Connection con = DriverManager.getConnection(url, usrname, pwd);
		
		
		Statement s = con.createStatement();
		
		ResultSet update = s.executeQuery("UPDATE MATCHRANGES SET MEDIUMMATCH = 10 WHERE ID = 1");
		ResultSet update2 = s.executeQuery("UPDATE VOLPAYCONFIGURATION SET VALUE ='https://localhost:8443/VolPayHubBankSimulator/rest/afirme/dev/volpay_api/v1/ValidationTX/A/ABA' WHERE NAME = 'TransactionValidationService'");
		
		
		      
		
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
