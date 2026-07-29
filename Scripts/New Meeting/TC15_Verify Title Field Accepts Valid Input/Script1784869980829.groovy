import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import org.openqa.selenium.Keys as Keys
import internal.GlobalVariable as GlobalVariable
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

WebUI.callTestCase(
	findTestCase('Test Cases/Calendar Tab/TC6_Validate New Meeting Button Function'),
	[
		('username') : username,
		('password') : password,
		('appUrl') : appUrl,
		('expectedCreateMeetingUrl') : expectedCreateMeetingUrl,
		('closeBrowserAfterTest') : false
	],
	FailureHandling.STOP_ON_FAILURE
)

String dynamicMeetingTitle = "Automation Meeting " +
LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_New_Meeting/new_Meeting_Form'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_New_Meeting/input_Meeting_Title'), 10)

WebUI.setText(findTestObject('Object Repository/Page_New_Meeting/input_Meeting_Title'), dynamicMeetingTitle)

WebUI.verifyElementAttributeValue(findTestObject('Object Repository/Page_New_Meeting/input_Meeting_Title'), 'value', dynamicMeetingTitle, 
    5)

WebUI.verifyElementNotPresent(findTestObject('Object Repository/Page_New_Meeting/error_Title_Any'), 2)

if (closeBrowserAfterTest.toString().toBoolean()) {
	WebUI.closeBrowser()
}

