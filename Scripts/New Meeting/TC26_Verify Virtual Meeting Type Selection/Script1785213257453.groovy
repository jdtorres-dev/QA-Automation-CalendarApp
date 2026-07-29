import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

Closure<String> xpathLiteral = { String value ->
    if (!value.contains("'")) {
        return "'${value}'"
    }

    if (!value.contains('"')) {
        return '"' + value + '"'
    }

    return "concat('" + value.replace("'", "',\"'\",'") + "')"
}

Closure<TestObject> dynamicOption = { String objectName, Object optionValue ->
    String selectedValue = optionValue?.toString()?.trim()
    TestObject optionObject = new TestObject(selectedValue ? "dynamic_${objectName}_${selectedValue}" : "dynamic_first_${objectName}")

    if (selectedValue) {
        optionObject.addProperty('xpath', ConditionType.EQUALS, "//*[@role = 'option' and normalize-space(.) = ${xpathLiteral(selectedValue)}]")
    } else {
        optionObject.addProperty('xpath', ConditionType.EQUALS, "(//*[@role = 'option'])[1]")
    }

    return optionObject
}

try {
    // Reuse TC21 for valid login, New Meeting redirection, and valid Start/End date/time entry.
    WebUI.callTestCase(findTestCase('Test Cases/New Meeting/TC21_Verify StartDateTime and EndDateTime Field Accepts Valid Value'),
        [('expectedCreateMeetingUrl') : expectedCreateMeetingUrl, ('password') : password, ('appUrl') : appUrl, ('username') : username,
            ('closeBrowserAfterTest') : false], FailureHandling.STOP_ON_FAILURE)

    TestObject virtualMeetingType = findTestObject('Object Repository/Page_New_Meeting/radio_Virtual_Meeting_Type')
    TestObject virtualPlatformLabel = findTestObject('Object Repository/Page_New_Meeting/label_Virtual_Platform')
    TestObject virtualPlatformButton = findTestObject('Object Repository/Page_New_Meeting/button_Virtual_Platform')
    TestObject meetingLinkLabel = findTestObject('Object Repository/Page_New_Meeting/label_Meeting_Link')
    TestObject autoGenerateRadio = findTestObject('Object Repository/Page_New_Meeting/radio_Auto_Generate')
    TestObject pasteManuallyRadio = findTestObject('Object Repository/Page_New_Meeting/radio_Paste_Manually')
    TestObject meetingLinkInput = findTestObject('Object Repository/Page_New_Meeting/input_Meeting_Link')
    TestObject connectYourAccountWarning = findTestObject('Object Repository/Page_New_Meeting/warning_Connect_Your_Account')

    TestObject virtualPlatformOption = dynamicOption('virtualPlatformOption', virtualPlatformName)

    String selectedMeetingLinkOption = meetingLinkOption?.toString()?.trim()

    if (!selectedMeetingLinkOption) {
        selectedMeetingLinkOption = 'Paste manually'
    }

    Boolean selectedPlatformConnected = isSelectedPlatformConnected?.toString()?.trim()?.equalsIgnoreCase('true')

    // Select/assert Virtual meeting type. Virtual is expected to be the default selected meeting type.
    WebUI.waitForElementPresent(virtualMeetingType, 2)
    WebUI.waitForElementVisible(virtualMeetingType, 2)
    WebUI.verifyElementVisible(virtualMeetingType)
    WebUI.click(virtualMeetingType, FailureHandling.OPTIONAL)

    // When Virtual is selected, Virtual Platform must be visible.
    WebUI.waitForElementPresent(virtualPlatformLabel, 2)
    WebUI.waitForElementVisible(virtualPlatformLabel, 2)
    WebUI.verifyElementVisible(virtualPlatformLabel)

    WebUI.waitForElementPresent(virtualPlatformButton, 2)
    WebUI.waitForElementVisible(virtualPlatformButton, 2)
    WebUI.verifyElementVisible(virtualPlatformButton)

    // Choose a virtual platform option.
    WebUI.waitForElementClickable(virtualPlatformButton, 2)
    WebUI.click(virtualPlatformButton)

    WebUI.waitForElementPresent(virtualPlatformOption, 2)
    WebUI.waitForElementVisible(virtualPlatformOption, 2)
    WebUI.waitForElementClickable(virtualPlatformOption, 2)
    WebUI.click(virtualPlatformOption)
    WebUI.verifyElementAttributeValue(virtualPlatformButton, 'aria-expanded', 'false', 5, FailureHandling.OPTIONAL)

    // After choosing an option, Auto-generate and Paste manually radio buttons must be visible.
    WebUI.waitForElementPresent(meetingLinkLabel, 2)
    WebUI.waitForElementVisible(meetingLinkLabel, 2)
    WebUI.verifyElementVisible(meetingLinkLabel)

    WebUI.waitForElementPresent(autoGenerateRadio, 2)
    WebUI.waitForElementVisible(autoGenerateRadio, 2)
    WebUI.verifyElementVisible(autoGenerateRadio)

    WebUI.waitForElementPresent(pasteManuallyRadio, 2)
    WebUI.waitForElementVisible(pasteManuallyRadio, 2)
    WebUI.verifyElementVisible(pasteManuallyRadio)

    if (selectedMeetingLinkOption.equalsIgnoreCase('Auto-generate') || selectedMeetingLinkOption.equalsIgnoreCase('Auto generate')) {
        WebUI.waitForElementClickable(autoGenerateRadio, 5)
        WebUI.click(autoGenerateRadio)

        if (!selectedPlatformConnected) {
            WebUI.waitForElementPresent(connectYourAccountWarning, 5)
            WebUI.waitForElementVisible(connectYourAccountWarning, 5)
            WebUI.verifyElementVisible(connectYourAccountWarning)
        }
    } else if (selectedMeetingLinkOption.equalsIgnoreCase('Paste manually')) {
        WebUI.waitForElementClickable(pasteManuallyRadio, 5)
        WebUI.click(pasteManuallyRadio)

        WebUI.waitForElementPresent(meetingLinkInput, 5)
        WebUI.waitForElementVisible(meetingLinkInput, 5)
        WebUI.verifyElementVisible(meetingLinkInput)
        WebUI.setText(meetingLinkInput, meetingLink)
    } else {
        KeywordUtil.markFailed("Unsupported meetingLinkOption: '${selectedMeetingLinkOption}'. Use 'Auto-generate' or 'Paste manually'.")
    }
}
finally {
    if (closeBrowserAfterTest?.toString()?.equalsIgnoreCase('true')) {
        WebUI.closeBrowser()
    }
}
