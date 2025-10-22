package login

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

class LoginKeyword {

	@Keyword
	def loginToCura(String username, String password) {
		WebUI.openBrowser('')
		WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')
		WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/i_CURA Healthcare_fa fa-bars'))
		WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/a'))

		if (username != null) {
			WebUI.setText(findTestObject('Object Repository/Page_CURA Healthcare Service/input_Username_txt-username'), username)
		}
		if (password != null) {
			WebUI.setText(findTestObject('Object Repository/Page_CURA Healthcare Service/input_Password_txt-password'), password)
		}

		WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/button_Password_btn-login'))

		return WebUI.getUrl()
	}

	@Keyword
	def verifyLogin(String expectedResult) {
		if (expectedResult == 'Success') {
			WebUI.verifyElementPresent(findTestObject('Object Repository/Page_CURA Healthcare Service/button_Password_btn-login'),5)
			//			WebUI.verifyElementPresent(findTestObject('AppointmentPage/form_MakeAppointment'), 5)
		} else {
			WebUI.verifyElementPresent(findTestObject('Object Repository/Page_CURA Healthcare Service/p_Login_lead text-danger'), 5)
		}
	}
}
