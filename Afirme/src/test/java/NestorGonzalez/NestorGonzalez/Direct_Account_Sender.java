package NestorGonzalez.NestorGonzalez;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

public class Direct_Account_Sender {

	@Test
	public void senderMX() throws SQLException, InterruptedException, IOException {
		
		jdbcConnection db = new jdbcConnection();
		BeneficiaryNameTestModified bn = new BeneficiaryNameTestModified();
		XMLValidatorTest_Updated_AAAAAAAAA pcs = new XMLValidatorTest_Updated_AAAAAAAAA();
		ControlledAccount oa = new ControlledAccount();
		SendPacs008Test p8 = new SendPacs008Test();
		XMLValidatorTest_Updated_TRCK xm = new XMLValidatorTest_Updated_TRCK();
		jdbcConnectionClosedACC ac = new jdbcConnectionClosedACC();
		XMLValidatorTest_pacs004 pc04 = new XMLValidatorTest_pacs004();
		FirstTransactionTest icc = new FirstTransactionTest();
		
		pcs.oracleDBconecction();
		pcs.pacs008SenderMX();
		pcs.ackMejorado();
		ac.oracleDBconecctionActiveAcc();
		p8.senderMX();
		icc.firstTransaction();
		oa.cleanXML();
		oa.cleanXMLPacs004();
		xm.validatexmlSenderMX();
		pc04.validatexmlSenderMX();
		pc04.validatexmlSenderMX2();
		
		
		
		/*bn.beneNameValidation();
		bn.cleanXML();
		xm.validatexml();*/
		
	}
	
}
