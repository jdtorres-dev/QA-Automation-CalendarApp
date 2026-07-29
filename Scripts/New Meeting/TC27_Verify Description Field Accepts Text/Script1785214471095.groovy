import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

try {
    // Reuse TC26 for valid login, New Meeting setup, valid date/time entry, and virtual meeting details.
    WebUI.callTestCase(findTestCase('Test Cases/New Meeting/TC26_Verify Virtual Meeting Type Selection'),
        [('expectedCreateMeetingUrl') : expectedCreateMeetingUrl, ('password') : password, ('appUrl') : appUrl, ('username') : username,
            ('closeBrowserAfterTest') : false, ('virtualPlatformName') : virtualPlatformName, ('meetingLink') : meetingLink,
            ('meetingLinkOption') : meetingLinkOption, ('isSelectedPlatformConnected') : isSelectedPlatformConnected], FailureHandling.STOP_ON_FAILURE)

    TestObject descriptionField = findTestObject('Object Repository/Page_New_Meeting/textarea_Meeting_Description')
    String expectedDescription = meetingDescription?.toString()

    WebUI.waitForElementPresent(descriptionField, 10)
    WebUI.waitForElementVisible(descriptionField, 10)
    WebUI.scrollToElement(descriptionField, 10)
    WebUI.verifyElementVisible(descriptionField)

    WebUI.click(descriptionField)
    WebUI.setText(descriptionField, expectedDescription)

    WebUI.waitForElementVisible(descriptionField, 5)
    String actualDescription = WebUI.getText(descriptionField)?.trim()

    if (actualDescription != expectedDescription) {
        KeywordUtil.markFailed("Description field text mismatch. Expected: '${expectedDescription}', Actual: '${actualDescription}'")
    }
}
finally {
    if (closeBrowserAfterTest?.toString()?.equalsIgnoreCase('true')) {
        WebUI.closeBrowser()
    }
}
