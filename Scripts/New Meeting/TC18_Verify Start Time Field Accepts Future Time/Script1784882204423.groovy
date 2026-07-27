import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.time.LocalTime
import java.time.format.DateTimeFormatter

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String startTimeObjectId = 'Object Repository/Page_New_Meeting/input_Start_Time'
String expectedCreateMeetingUrl = 'https://calendar-77-uat.ap-southeast-1.elasticbeanstalk.com/calendar/create'

WebUI.callTestCase(
    findTestCase('Calendar Tab/TC6_Validate New Meeting Button Function'),
    [
        ('closeBrowserAfterTest') : false
    ],
    FailureHandling.STOP_ON_FAILURE
)

WebUI.verifyMatch(WebUI.getUrl(), expectedCreateMeetingUrl, false, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementVisible(findTestObject(startTimeObjectId), FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementClickable(findTestObject(startTimeObjectId), FailureHandling.STOP_ON_FAILURE)

String futureTime = LocalTime.now().plusHours(1).withSecond(0).withNano(0).format(DateTimeFormatter.ofPattern('HH:mm'))

WebUI.click(findTestObject(startTimeObjectId))
WebUI.setText(findTestObject(startTimeObjectId), futureTime)

String actualStartTime = WebUI.getAttribute(findTestObject(startTimeObjectId), 'value')
WebUI.verifyMatch(actualStartTime, futureTime, false, FailureHandling.STOP_ON_FAILURE)

WebUI.comment("Start Time field accepted future time: ${futureTime}")

WebUI.closeBrowser()