package NestorGonzalez.NestorGonzalez;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

public class E2ETest {

	@Test
	public void beneNameNew() throws SQLException, InterruptedException, IOException {
		
		jdbcConnection db = new jdbcConnection();
		BeneficiaryNameTestModified bn = new BeneficiaryNameTestModified();
		XMLValidatorTest_Updated_AAAAAAAAA pcs = new XMLValidatorTest_Updated_AAAAAAAAA();
		SendPacs008Test p8 = new SendPacs008Test();
		XMLValidatorTest_Updated_TRCK xm = new XMLValidatorTest_Updated_TRCK();
		XMLValidatorTest_pacs004 pc04 = new XMLValidatorTest_pacs004();
		
		pcs.oracleDBconecction();
		pcs.pacs008Mejorado();
		pcs.ackMejorado();
		db.oracleDBconecction();
		p8.pacs008();
		bn.beneNameValidation();
		bn.cleanXML();
		bn.cleanXMLPacs004();
		xm.validatexml();
		pc04.validatexmlBeneName();
		pc04.validatexmlBeneName2();
		
	}
	
}
