package NestorGonzalez.NestorGonzalez;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

public class Direct_Account_Invalid {

	@Test
	public void InvalidAccount() throws SQLException, InterruptedException, IOException {
		
		jdbcConnection db = new jdbcConnection();
		BeneficiaryNameTestModified bn = new BeneficiaryNameTestModified();
		XMLValidatorTest_Updated_AAAAAAAAA pcs = new XMLValidatorTest_Updated_AAAAAAAAA();
		ControlledAccount oa = new ControlledAccount();
		SendPacs008Test p8 = new SendPacs008Test();
		XMLValidatorTest_Updated_TRCK xm = new XMLValidatorTest_Updated_TRCK();
		jdbcConnectionClosedACC ac = new jdbcConnectionClosedACC();
		XMLValidatorTest_pacs004 pc04 = new XMLValidatorTest_pacs004();
		
		pcs.oracleDBconecction();
		pcs.pacs008Mejorado();
		pcs.ackMejorado();
		ac.oracleDBconecctionInvalidAcc();
		p8.pacs008();
		oa.controlledAccoutn();
		oa.cleanXML();
		oa.cleanXMLPacs004();
		xm.validatexmlInvalidAcc();
		pc04.validatexmlInvalidAccount();
		pc04.validatexmlInvalidAccount2();
		
		
		
		/*bn.beneNameValidation();
		bn.cleanXML();
		xm.validatexml();*/
		
	}
	
}
