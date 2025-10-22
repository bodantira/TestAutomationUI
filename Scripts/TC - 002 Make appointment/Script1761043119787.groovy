import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

import login.LoginKeyword as Login
import appointment.AppointmentKeyword as Appointment
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI


def data = findTestData('LoginData')
def dataAppointment = findTestData('AppointmentData')
Login loginKeyword = new Login()
Appointment makeAppointment = new Appointment()
//Login to System
for (def i = 0; i < dataAppointment.getRowNumbers(); i++) {
	if (dataAppointment.internallyGetValue('TestCaseID', i) == ('TC00'+(i+1))) {
		String username = data.internallyGetValue('Username', 0)
		String password = data.internallyGetValue('Password', 0)
		loginKeyword.loginToCura(username, password)
		String Facility = dataAppointment.internallyGetValue('Facility', i)
		String Comment = dataAppointment.internallyGetValue('comment', i)
		String expectedResult = data.internallyGetValue('ExpectedResult', i)
		makeAppointment.makeAppointment(Facility, true, 'Medicare', 'I will visit at 2 PM')
		// Verification
		makeAppointment.verifyAppointment(Facility, 'Medicare', 'I will visit at 2 PM')
		WebUI.closeBrowser()
	}
}



