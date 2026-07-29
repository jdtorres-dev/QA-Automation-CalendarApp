import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import java.time.LocalDate as LocalDate
import java.time.format.DateTimeFormatter as DateTimeFormatter

boolean shouldCloseBrowser = (closeBrowserAfterTest == null) ? true : closeBrowserAfterTest.toString().toBoolean()

try {
    WebUI.callTestCase(findTestCase('Test Cases/Calendar Tab/TC6_Validate New Meeting Button Function'), [
        ('username')                : username,
        ('password')                : password,
        ('appUrl')                  : appUrl,
        ('expectedCreateMeetingUrl') : expectedCreateMeetingUrl,
        ('closeBrowserAfterTest')   : false
    ], FailureHandling.STOP_ON_FAILURE)

    WebUI.verifyMatch(WebUI.getUrl(), expectedCreateMeetingUrl, false)
	
	
	WebUI.verifyElementPresent(findTestObject('Object Repository/Page_New_Meeting/input_Start_Date'), 10)
	
	WebUI.click(findTestObject('Object Repository/Page_New_Meeting/input_Start_Date'))
	
	String todayDate = LocalDate.now().format(DateTimeFormatter.ofPattern('yyyy-MM-dd'))
	
	// Set value for HTML5 type="date" input
	WebUI.executeJavaScript(("document.getElementById('startDate').value='$todayDate';" + 'document.getElementById(\'startDate\').dispatchEvent(new Event(\'input\', {bubbles:true}));') +
		'document.getElementById(\'startDate\').dispatchEvent(new Event(\'change\', {bubbles:true}));', null)
	
	WebUI.verifyElementAttributeValue(findTestObject('Object Repository/Page_New_Meeting/input_Start_Date'), 'value', todayDate,
		10)
	
	WebUI.verifyElementNotPresent(findTestObject('Object Repository/Page_New_Meeting/error_Start_Date_Required'), 2)

    TestObject allDayCheckbox = findTestObject('Object Repository/Page_New_Meeting/checkbox_All_Day')

    WebUI.waitForElementVisible(allDayCheckbox, 10)
    WebUI.verifyElementClickable(allDayCheckbox)

    boolean isAlreadyChecked = WebUI.verifyElementChecked(allDayCheckbox, 1, FailureHandling.OPTIONAL)

    if (isAlreadyChecked) {
        WebUI.uncheck(allDayCheckbox)
        WebUI.verifyElementNotChecked(allDayCheckbox, 5)
    }

    WebUI.check(allDayCheckbox)
    WebUI.verifyElementChecked(allDayCheckbox, 10)
} finally {
    if (shouldCloseBrowser) {
        WebUI.closeBrowser()
    }
}
