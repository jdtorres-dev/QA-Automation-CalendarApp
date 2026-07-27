import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String newMeetingButtonObjectId = 'Object Repository/Page_Calendar_UAT/button_New_Meeting'

try {
    WebUI.callTestCase(findTestCase('Test Cases/Login/TC2_Valid Login Creds'), [
        ('username') : username,
        ('password') : password,
        ('appUrl') : appUrl,
        ('closeBrowserAfterLogin') : false
    ], FailureHandling.STOP_ON_FAILURE)

    WebUI.waitForElementVisible(findTestObject(newMeetingButtonObjectId), 20)
    WebUI.verifyElementVisible(findTestObject(newMeetingButtonObjectId), FailureHandling.STOP_ON_FAILURE)
    WebUI.verifyElementClickable(findTestObject(newMeetingButtonObjectId), FailureHandling.STOP_ON_FAILURE)

    WebUI.click(findTestObject(newMeetingButtonObjectId))
    WebUI.waitForPageLoad(20)
    WebUI.delay(1)

    WebUI.verifyMatch(WebUI.getUrl(), expectedCreateMeetingUrl, false, FailureHandling.STOP_ON_FAILURE)
} finally {
	if (closeBrowserAfterTest.toString().toBoolean()) {
        WebUI.closeBrowser()
    }
}
