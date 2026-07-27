import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

// Reuse TC6 for login and clicking the New Meeting button.
WebUI.callTestCase(findTestCase('Calendar Tab/TC6_Validate New Meeting Button Function'), [
    ('username') : username,
    ('password') : password,
    ('appUrl') : appUrl,
    ('expectedCreateMeetingUrl') : expectedCreateMeetingUrl,
    ('closeBrowserAfterTest') : false
], FailureHandling.STOP_ON_FAILURE)

// Verify and click the End Time field.
def endTimeField = findTestObject('Page_New_Meeting/input_End_Time')
WebUI.verifyElementVisible(endTimeField)
WebUI.verifyElementClickable(endTimeField)
WebUI.click(endTimeField)

String futureTime = LocalTime.now().plusHours(1).withSecond(0).withNano(0).format(DateTimeFormatter.ofPattern('HH:mm'))
WebUI.setText((endTimeField), futureTime)

String actualEndTime = WebUI.getAttribute((endTimeField), 'value')
WebUI.verifyMatch(actualEndTime, futureTime, false, FailureHandling.STOP_ON_FAILURE)

WebUI.closeBrowser()