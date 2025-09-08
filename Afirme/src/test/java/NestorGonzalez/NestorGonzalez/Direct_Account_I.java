package NestorGonzalez.NestorGonzalez;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

public class Direct_Account_I {

	@Test
	public void InnactiveAccount() throws SQLException, InterruptedException, IOException {
		
		jdbcConnection db = new jdbcConnection();
		BeneficiaryNameTestModified bn = new BeneficiaryNameTestModified();
		XMLValidatorTest_Updated_AAAAAAAAA pcs = new XMLValidatorTest_Updated_AAAAAAAAA();
		ControlledAccount oa = new ControlledAccount();
		SendPacs008Test p8 = new SendPacs008Test();
		XMLValidatorTest_Updated_TRCK xm = new XMLValidatorTest_Updated_TRCK();
		jdbcConnectionClosedACC ac = new jdbcConnectionClosedACC();
		XMLValidatorTest_pacs004 pc04 = new XMLValidatorTest_pacs004();
		InnactiveAccountTest icc = new InnactiveAccountTest();
		
		pcs.oracleDBconecction();
		pcs.pacs008Mejorado();
		pcs.ackMejorado();
		ac.oracleDBconecctionInnactiveAcc();
		p8.pacs008();
		icc.InnactiveAccoutn();
		oa.cleanXML();
		oa.cleanXMLPacs004();
		xm.validatexmlInnactiveAcc();
		pc04.validatexmlInnactiveAccount();
		pc04.validatexmlInnactiveAccount2();
		
		
		
		/*bn.beneNameValidation();
		bn.cleanXML();
		xm.validatexml();*/
		
	}
	
}
