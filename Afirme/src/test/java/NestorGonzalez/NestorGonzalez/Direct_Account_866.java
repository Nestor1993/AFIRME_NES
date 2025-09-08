package NestorGonzalez.NestorGonzalez;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

public class Direct_Account_866 {

	@Test
	public void Branch866() throws SQLException, InterruptedException, IOException {
		
		jdbcConnection db = new jdbcConnection();
		BeneficiaryNameTestModified bn = new BeneficiaryNameTestModified();
		XMLValidatorTest_Updated_AAAAAAAAA pcs = new XMLValidatorTest_Updated_AAAAAAAAA();
		ControlledAccount oa = new ControlledAccount();
		SendPacs008Test p8 = new SendPacs008Test();
		XMLValidatorTest_Updated_TRCK xm = new XMLValidatorTest_Updated_TRCK();
		jdbcConnectionClosedACC ac = new jdbcConnectionClosedACC();
		XMLValidatorTest_pacs004 pc04 = new XMLValidatorTest_pacs004();
		Branch866Test br = new Branch866Test();
		
		pcs.oracleDBconecction();
		pcs.pacs008Mejorado();
		pcs.ackMejorado();
		ac.oracleDBconecctionBranch866Acc();
		p8.pacs008();
		br.branch866();
		oa.cleanXML();
		oa.cleanXMLPacs004();
		xm.validatexmlBranch866();
		pc04.validatexmlBranch866();
		pc04.validatexmlBranch8662();
		
		
		
		/*bn.beneNameValidation();
		bn.cleanXML();
		xm.validatexml();*/
		
	}
	
}
