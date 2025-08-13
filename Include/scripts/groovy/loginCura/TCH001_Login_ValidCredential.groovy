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

class Login_ValidCredential {

	@Given("user navigates to the website")
	def navigatesToCura() {
		WebUI.openBrowser('')
		WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')
		WebUI.maximizeWindow()
	}

	@When("user clicks Login menu on the hamburger button")
	def clickHamburgerBtn() {
		WebUI.click(findTestObject('Object Repository/Login/btn_hamburger'))
		WebUI.click(findTestObject('Object Repository/Login/btn_sidebar_Login'))
	}

	@And("user blank all the field")
	def blankAllLoginFields() {
		WebUI.setText(findTestObject('Object Repository/Login/input_Username'), '')
		WebUI.setText(findTestObject('Object Repository/Login/input_Password'), '')
	}

	@And("user leaves username blank and enter valid (.*)")
	def blankUsername(String password) {
		WebUI.setText(findTestObject('Object Repository/Login/input_Username'), '')
		WebUI.setText(findTestObject('Object Repository/Login/input_Password'), password)
	}

	@And("user enters valid (.*) and leaves password blank")
	def blankPassword(String username) {
		WebUI.setText(findTestObject('Object Repository/Login/input_Username'), username)
		WebUI.setText(findTestObject('Object Repository/Login/input_Password'), '')
	}

	@And("user enters invalid (.*) and invalid (.*)")
	def invalidCredentials(String username, String password) {
		WebUI.setText(findTestObject('Object Repository/Login/input_Username'), username)
		WebUI.setText(findTestObject('Object Repository/Login/input_Password'), password)
	}

	@And("user enters invalid (.*) and valid (.*)")
	def invalidUsername(String username, String password) {
		WebUI.setText(findTestObject('Object Repository/Login/input_Username'), username)
		WebUI.setText(findTestObject('Object Repository/Login/input_Password'), password)
	}

	@And("user enters valid (.*) and invalid (.*)")
	def invalidPassword(String username, String password) {
		WebUI.setText(findTestObject('Object Repository/Login/input_Username'), username)
		WebUI.setText(findTestObject('Object Repository/Login/input_Password'), password)
	}



	@And("user clicks Login button on the Login page")
	def clickLoginBtnSidebar() {
		WebUI.click(findTestObject('Object Repository/Login/btn_Login_LoginPage'))
	}

	@Then("user fails to login")
	def userVerifyErrorMessage() {
		WebUI.verifyElementPresent(findTestObject('Object Repository/Login/label_errorMessage_Login failed'), 0)
	}


	@And("user enters valid (.*) and valid (.*)")
	def inputValidCredentials(String username, String password) {
		WebUI.verifyElementPresent(findTestObject('Object Repository/Login/label_Please login to make appointment'),0)
		WebUI.setText(findTestObject('Object Repository/Login/input_Username'), username)
		WebUI.setText(findTestObject('Object Repository/Login/input_Password'), password)
	}

	@Then("user is successfully logged in")
	def successLoggedIn() {
		WebUI.verifyElementPresent(findTestObject('Object Repository/Login/label_header_MakeAppointment'), 0)
	}
}
