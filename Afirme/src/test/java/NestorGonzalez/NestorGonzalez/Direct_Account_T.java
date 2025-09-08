package NestorGonzalez.NestorGonzalez;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

public class Direct_Account_T {

	@Test
	public void NoDebitsAccount() throws SQLException, InterruptedException, IOException {
		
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
		ac.oracleDBconecctionNoDebitAcc();;
		p8.pacs008();
		oa.controlledAccoutn();
		oa.cleanXML();
		oa.cleanXMLPacs004();
		xm.validatexmlNoDebitsAcc();
		pc04.validatexmlNoDebitsAccount();
		pc04.validatexmlNoDebitsAccount2();
		
		
		
		/*bn.beneNameValidation();
		bn.cleanXML();
		xm.validatexml();*/
		
	}
	
}
