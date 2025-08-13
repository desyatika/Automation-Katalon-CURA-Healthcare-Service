package makeAppointment
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.checkpoint.CheckpointFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testcase.TestCaseFactory
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
import org.openqa.selenium.By

import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.webui.driver.DriverFactory

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import com.kms.katalon.core.mobile.helper.MobileElementCommonHelper
import com.kms.katalon.core.util.KeywordUtil

import com.kms.katalon.core.webui.exception.WebElementNotFoundException

import cucumber.api.java.en.And
import cucumber.api.java.en.Given
import cucumber.api.java.en.Then
import cucumber.api.java.en.When

class makeAppointment_CURA_HealthCare {

	@And("user selects Facility dropdown")
	def clickFacilityDropdown() {
		WebUI.waitForElementClickable(findTestObject('Object Repository/Make Appointment/dropDown_Facility'), 10)
		//WebUI.click(findTestObject('Object Repository/Make Appointment/dropDown_Facility'))
	}

	@And("user check Apply for Hospital Readmission")
	def checkApplyHospitalReadmission() {
		WebUI.click(findTestObject('Object Repository/Make Appointment/tick_hospital_readmission'))
	}

	@And("user selects Medicaid program")
	def tickMedicaProgram() {
		WebUI.click(findTestObject('Object Repository/Make Appointment/tick_Medicare_programs'))
	}

	@And("user choose visit date")
	def selectVisitDate() {
		WebUI.setText(findTestObject('Object Repository/Make Appointment/inputField_Visit Date'), '30/08/2025')
	}

	@And("user enters a (.*)")
	def enterComment(String comment) {
		WebUI.setText(findTestObject('Object Repository/Make Appointment/inputText_Comment'), comment)
	}

	@When("user clicks Book Appointment button")
	def submitAppointment() {
		WebUI.click(findTestObject('Object Repository/Make Appointment/button_Book Appointment_MakeAppointmentPage'))
	}

	@Then("appointment is booked successfully")
	def verifyBookedSuccessfully() {
		WebUI.verifyElementPresent(findTestObject('Object Repository/Make Appointment/label_Appointment Confirmation'), 0)
	}
}
