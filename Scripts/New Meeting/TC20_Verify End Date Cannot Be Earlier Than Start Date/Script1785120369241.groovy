import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.Keys as Keys
import java.time.LocalDate as LocalDate
import java.time.format.DateTimeFormatter as DateTimeFormatter
import java.time.LocalTime
import java.time.format.DateTimeFormatter
// Reuse TC6 for login and New Meeting button redirection.
WebUI.callTestCase(findTestCase('Calendar Tab/TC6_Validate New Meeting Button Function'), [
    ('username') : username,
    ('password') : password,
    ('appUrl') : appUrl,
    ('expectedCreateMeetingUrl') : expectedCreateMeetingUrl,
    ('closeBrowserAfterTest') : false
], FailureHandling.STOP_ON_FAILURE)
WebUI.waitForElementVisible(findTestObject('Object Repository/Page_New_Meeting/new_Meeting_Form'), 10)

// Enter required scheduling details with End Date earlier than Start Date.
WebUI.setText(findTestObject('Object Repository/Page_New_Meeting/input_Meeting_Title'), meetingTitle)

String todayDate = LocalDate.now().format(DateTimeFormatter.ofPattern('yyyy-MM-dd'))

// Set value for HTML5 type="date" input
WebUI.executeJavaScript(("document.getElementById('startDate').value='$todayDate';" + 'document.getElementById(\'startDate\').dispatchEvent(new Event(\'input\', {bubbles:true}));') + 
    'document.getElementById(\'startDate\').dispatchEvent(new Event(\'change\', {bubbles:true}));', null)

// Set value for HTML5 type="date" input
WebUI.executeJavaScript(("document.getElementById('endDate').value='$endDate';" + 'document.getElementById(\'endDate\').dispatchEvent(new Event(\'input\', {bubbles:true}));') + 
    'document.getElementById(\'endDate\').dispatchEvent(new Event(\'change\', {bubbles:true}));', null)

DateTimeFormatter formatter = DateTimeFormatter.ofPattern('HH:mm')

// Start time = current time + 1 hour
LocalTime start = LocalTime.now()
		.plusHours(1)
		.withSecond(0)
		.withNano(0)

// End time = start time + 1 hour
LocalTime end = start.plusHours(1)

// Format values
String startTime = start.format(formatter)
String endTime = end.format(formatter)

WebUI.click(findTestObject('Object Repository/Page_New_Meeting/input_Start_Time'))

WebUI.setText(findTestObject('Object Repository/Page_New_Meeting/input_Start_Time'), startTime)

WebUI.click(findTestObject('Object Repository/Page_New_Meeting/input_End_Time'))

WebUI.setText(findTestObject('Object Repository/Page_New_Meeting/input_End_Time'), endTime)

// Attempt to proceed/create despite invalid date range.
WebUI.click(findTestObject('Object Repository/Page_New_Meeting/button_Next'))

// Verify date-range validation appears and the user cannot proceed to Summary/create the meeting.
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/error_End_Date_Before_Start_Date'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/button_Summary_Tab_Disabled'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_New_Meeting/new_Meeting_Form'), 5)

WebUI.closeBrowser()
