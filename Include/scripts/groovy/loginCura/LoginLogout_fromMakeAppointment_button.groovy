package loginCura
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

class Login_Logout_fromMakeAppointment_button {

	@When("user clicks Make Appointment button")
	def clickMakeAppointmentBtn() {
		WebUI.waitForElementClickable(findTestObject('Object Repository/Login/btn_Make Appointment'), 10)
		WebUI.click(findTestObject('Object Repository/Login/btn_Make Appointment'))
	}

	@Then("user is redirected to Login page")
	def onTheLoginPage() {
		WebUI.verifyElementPresent(findTestObject('Object Repository/Login/label_Please login to make appointment'), 0)
	}

	@When("user clicks Logout menu on the hamburger button")
	def clickLogoutBtn() {
		WebUI.click(findTestObject('Object Repository/Login/btn_hamburger'))
		WebUI.click(findTestObject('Object Repository/Logout/btn_sidebar_Logout'))
	}

	@Then("user is redirected to the homepage")
	def redirectToHomepage() {
		WebUI.verifyElementPresent(findTestObject('Object Repository/Login/label_homepage_CuraHealthcareService'), 0)
	}
}
