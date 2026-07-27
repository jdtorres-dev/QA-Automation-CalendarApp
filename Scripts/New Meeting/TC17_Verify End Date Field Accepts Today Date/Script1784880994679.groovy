import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.time.LocalDate
import java.time.format.DateTimeFormatter

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCaseFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(findTestCase('Calendar Tab/TC6_Validate New Meeting Button Function'), [
    ('username') : username,
    ('password') : password,
    ('appUrl') : appUrl,
    ('expectedCreateMeetingUrl') : expectedCreateMeetingUrl,
	('closeBrowserAfterTest') : false
	
], FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Page_New_Meeting/input_End_Date'), 10)
WebUI.click(findTestObject('Page_New_Meeting/input_End_Date'))

String todayDate = LocalDate.now()
    .format(DateTimeFormatter.ofPattern('yyyy-MM-dd'))
	
	// Set value for HTML5 type="date" input
WebUI.executeJavaScript(
		"document.getElementById('endDate').value='${todayDate}';" +
		"document.getElementById('endDate').dispatchEvent(new Event('input', {bubbles:true}));" +
		"document.getElementById('endDate').dispatchEvent(new Event('change', {bubbles:true}));",
		null
	)
WebUI.verifyElementAttributeValue(findTestObject('Page_New_Meeting/input_End_Date'), 'value', todayDate, 10)
WebUI.verifyElementNotPresent(findTestObject('Object Repository/Page_New_Meeting/error_End_Date_Required'), 2)

WebUI.closeBrowser()
