package NestorGonzalez.NestorGonzalez;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

public class Direct_Sender_EUR {

	@Test
	public void SenderEur() throws SQLException, InterruptedException, IOException {
		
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
		pcs.pacs008SenderEur();
		pcs.ackMejorado();
		ac.oracleDBconecctionActiveAcc();
		p8.pacs008SenderEur();
		ca.closedAccoutn();
		oa.cleanXML();
		oa.cleanXMLPacs004();
		xm.validatexmlSenderEur();
		pc04.validatexmlSenderEur();
		pc04.validatexmlSenderEur2();
		
		
		
		/*bn.beneNameValidation();
		bn.cleanXML();
		xm.validatexml();*/
		
	}
	
}
