package appointment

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

class AppointmentKeyword {

	@Keyword
	def makeAppointment(String facility, boolean readmission, String healthcare, String comment) {
		WebUI.selectOptionByValue(findTestObject('Object Repository/Make_appointment/Page_CURA Healthcare Service/select_Facility_combo_facility'),
				facility, true)
		if(readmission == true) {
			WebUI.click(findTestObject('Object Repository/Make_appointment/Page_CURA Healthcare Service/input_Apply for hospital readmission_chk_ho_9218d5'))
		}

		WebUI.click(findTestObject("Object Repository/Make_appointment/Page_CURA Healthcare Service/label_${healthcare}_radio-inline"))

		WebUI.click(findTestObject('Object Repository/Make_appointment/Page_CURA Healthcare Service/input_Visit Date (Required)_txt_visit_date'))

		WebUI.click(findTestObject('Object Repository/Make_appointment/Page_CURA Healthcare Service/td_Sa_day'))

		WebUI.setText(findTestObject('Object Repository/Make_appointment/Page_CURA Healthcare Service/textarea_Comment_txt_comment'),
				comment)

		WebUI.click(findTestObject('Object Repository/Make_appointment/Page_CURA Healthcare Service/button_Comment_btn-book-appointment'))
		return WebUI.getUrl()
	}

	@Keyword
	def verifyAppointment(String facility, String healthcare, String comment) {
		WebUI.verifyElementPresent(findTestObject('Object Repository/Make_appointment/Page_CURA Healthcare Service/p_Facility_facility'),3)
		WebUI.verifyElementPresent(findTestObject('Object Repository/Make_appointment/Page_CURA Healthcare Service/p_Apply for hospital readmission_hospital_r_6297ca'),3)
		WebUI.verifyElementPresent(findTestObject('Object Repository/Make_appointment/Page_CURA Healthcare Service/p_Healthcare Program_program'),3)
		WebUI.verifyElementPresent(findTestObject('Object Repository/Make_appointment/Page_CURA Healthcare Service/p_Comment_comment'),3)
	}
}

//
//WebUI.closeBrowser()