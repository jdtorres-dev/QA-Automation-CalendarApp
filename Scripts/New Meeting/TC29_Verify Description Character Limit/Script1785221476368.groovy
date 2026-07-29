import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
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
    int maxAllowedCharacters = descriptionCharacterLimit.toString().toInteger()
    int charactersToEnter = excessCharacterCount.toString().toInteger()
    String longDescription = ('A' * charactersToEnter)

    WebUI.waitForElementPresent(descriptionField, 10)
    WebUI.waitForElementVisible(descriptionField, 10)
    WebUI.scrollToElement(descriptionField, 10)
    WebUI.verifyElementVisible(descriptionField)

    WebUI.click(descriptionField)
    WebUI.setText(descriptionField, longDescription)

    String actualDescription = WebUI.getAttribute(descriptionField, 'value') ?: ''
    int actualLength = actualDescription.length()

    TestObject descriptionValidationMessage = new TestObject('dynamic_description_character_limit_validation')
    descriptionValidationMessage.addProperty('xpath', ConditionType.EQUALS,
        "//*[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '5000') or " +
        "contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'character') or " +
        "contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'maximum') or " +
        "contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'limit')]", true)

    boolean isInputRestricted = actualLength <= maxAllowedCharacters
    boolean isValidationDisplayed = WebUI.verifyElementVisible(descriptionValidationMessage, FailureHandling.OPTIONAL)

    if (!isInputRestricted && !isValidationDisplayed) {
        KeywordUtil.markFailed("Description field accepted ${actualLength} characters with no validation displayed. Expected input to be restricted to ${maxAllowedCharacters} characters or a validation message to be displayed.")
    }

    KeywordUtil.logInfo("Description character limit verification completed. Characters entered: ${charactersToEnter}, actual field length: ${actualLength}, input restricted: ${isInputRestricted}, validation displayed: ${isValidationDisplayed}.")
}
finally {
    if (closeBrowserAfterTest?.toString()?.equalsIgnoreCase('true')) {
        WebUI.closeBrowser()
    }
}
