package NestorGonzalez.NestorGonzalez;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

public class Direct_Account_CLABE {

	@Test
	public void ClabeAccount() throws SQLException, InterruptedException, IOException {
		
		jdbcConnection db = new jdbcConnection();
		BeneficiaryNameTestModified bn = new BeneficiaryNameTestModified();
		XMLValidatorTest_Updated_AAAAAAAAA pcs = new XMLValidatorTest_Updated_AAAAAAAAA();
		ControlledAccount oa = new ControlledAccount();
		SendPacs008Test p8 = new SendPacs008Test();
		XMLValidatorTest_Updated_TRCK xm = new XMLValidatorTest_Updated_TRCK();
		jdbcConnectionClosedACC ac = new jdbcConnectionClosedACC();
		XMLValidatorTest_pacs004 pc04 = new XMLValidatorTest_pacs004();
		ClosedAccountTestParaProbar ca = new ClosedAccountTestParaProbar();
		
		pcs.oracleDBconecction();
		pcs.pacs008ClabeAccount();
		pcs.ackMejorado();
		ac.oracleDBconecctionActiveAcc();
		p8.pacs008ClabeAccount();
		ca.closedAccoutn();
		oa.cleanXML();
		oa.cleanXMLPacs004();
		xm.validatexmlClabeAccount();
		pc04.validatexmlClabeAccount();
		pc04.validatexmlClabeAccount2();
		
		
		
		/*bn.beneNameValidation();
		bn.cleanXML();
		xm.validatexml();*/
		
	}
	
}
