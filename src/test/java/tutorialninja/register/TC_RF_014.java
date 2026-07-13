package tutorialninja.register;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.base;
import pages.registerPage;

public class TC_RF_014 extends base {
	
	private registerPage register;
    private final String ExcpectedColor = "rgb(255, 0, 0)";
    
    @BeforeMethod
    public void setUpMethod() {
    	register = new registerPage(driver);
        register.regisatrationPageEntering();
    }

	@Test
	public void Verify_mandatory_fields_in_Register_Account_page_are_marked_with_red_color_symbol_of_first_Name() {

		// validating firstname * and color
		Assert.assertEquals(register.firstNameLabelSymbolContent().replace("\"", "").trim(), "*");
		Assert.assertTrue(register.firstNameLabelSymbolColor().contains(ExcpectedColor));
	}

	@Test
	public void Verify_mandatory_fields_in_Register_Account_page_are_marked_with_red_color_symbol_of_Secondname() {

		// validating secondname * and color
		Assert.assertEquals(register.secondNameLabelSymbolContent().replace("\"", "").trim(), "*");
		Assert.assertTrue(register.secondNameLabelSymbolColor().contains(ExcpectedColor));
	}

	@Test
	public void Verify_mandatory_fields_in_Register_Account_page_are_marked_with_red_color_symbol_of_email() {


		// validating email * and color
		Assert.assertEquals(register.emailLabelSymbolContent().replace("\"", "").trim(), "*");
		Assert.assertTrue(register.emailLabelSymbolColor().contains(ExcpectedColor));
	}

	@Test
	public void Verify_mandatory_fields_in_Register_Account_page_are_marked_with_red_color_symbol_of_phone() {

		// validating telephone * and color
		Assert.assertEquals(register.telePhoneLabelSymbolContent().replace("\"", "").trim(), "*");
		Assert.assertTrue(register.telePhoneLabelSymbolColor().contains(ExcpectedColor));
	}

	@Test
	public void Verify_mandatory_fields_in_Register_Account_page_are_marked_with_red_color_symbol_of_pswrd() {

		// validating paswrd * and color
		Assert.assertEquals(register.pswrdLabelSymbolContent().replace("\"", "").trim(), "*");
		Assert.assertTrue(register.pswrdPhoneLabelSymbolColor().contains(ExcpectedColor));
	}

	@Test
	public void Verify_mandatory_fields_in_Register_Account_page_are_marked_with_red_color_symbol_of_confrimpswrd() {


		// validating cnfrmpswrd * and color
		Assert.assertEquals(register.cnfrmpswrdLabelSymbolContent().replace("\"", "").trim(), "*");
		Assert.assertTrue(register.cnfrmpswrdPhoneLabelSymbolColor().contains(ExcpectedColor));
	}

	@Test
	public void Verify_mandatory_fields_in_Register_Account_page_are_marked_with_red_color_symbol_of_privacy_policy() {


		// validating privacyPolicy * and color
		Assert.assertEquals(register.privacyPolicyLabelSymbolContent().replace("\"", "").trim(), "*");
		Assert.assertTrue(register.privacyPolicyLabelSymbolColor().contains(ExcpectedColor));

	}

}
