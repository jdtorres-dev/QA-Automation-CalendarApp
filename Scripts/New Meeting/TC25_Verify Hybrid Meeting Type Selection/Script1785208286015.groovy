import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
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

    TestObject hybridMeetingType = findTestObject('Object Repository/Page_New_Meeting/radio_Hybrid_Meeting_Type')
    TestObject virtualPlatformButton = findTestObject('Object Repository/Page_New_Meeting/button_Virtual_Platform')
    TestObject selectVenueButton = findTestObject('Object Repository/Page_New_Meeting/button_Select_Venue')
    TestObject meetingLinkLabel = findTestObject('Object Repository/Page_New_Meeting/label_Meeting_Link')
    TestObject autoGenerateRadio = findTestObject('Object Repository/Page_New_Meeting/radio_Auto_Generate')
    TestObject pasteManuallyRadio = findTestObject('Object Repository/Page_New_Meeting/radio_Paste_Manually')
    TestObject meetingLinkInput = findTestObject('Object Repository/Page_New_Meeting/input_Meeting_Link')

    TestObject virtualPlatformOption = dynamicOption('virtualPlatformOption', virtualPlatformName)
    TestObject venueOption = dynamicOption('venueOption', venueName)

    WebUI.waitForElementClickable(hybridMeetingType, 2)
    WebUI.click(hybridMeetingType)

    WebUI.waitForElementPresent(virtualPlatformButton, 2)
    WebUI.waitForElementVisible(virtualPlatformButton, 2)
    WebUI.verifyElementVisible(virtualPlatformButton)

    WebUI.waitForElementClickable(virtualPlatformButton, 2)
    WebUI.click(virtualPlatformButton)

    WebUI.waitForElementPresent(virtualPlatformOption, 2)
    WebUI.waitForElementVisible(virtualPlatformOption, 2)
    WebUI.waitForElementClickable(virtualPlatformOption, 2)
    WebUI.click(virtualPlatformOption)
    WebUI.verifyElementAttributeValue(virtualPlatformButton, 'aria-expanded', 'false', 5, FailureHandling.OPTIONAL)

    WebUI.waitForElementPresent(meetingLinkLabel, 2)
    WebUI.waitForElementVisible(meetingLinkLabel, 2)
    WebUI.verifyElementVisible(meetingLinkLabel)

    WebUI.waitForElementPresent(autoGenerateRadio, 2)
    WebUI.waitForElementVisible(autoGenerateRadio, 2)
    WebUI.verifyElementVisible(autoGenerateRadio)

    WebUI.waitForElementPresent(pasteManuallyRadio, 2)
    WebUI.waitForElementVisible(pasteManuallyRadio, 2)
    WebUI.verifyElementVisible(pasteManuallyRadio)

    WebUI.waitForElementClickable(pasteManuallyRadio, 2)
    WebUI.click(pasteManuallyRadio)

    WebUI.waitForElementPresent(meetingLinkInput, 2)
    WebUI.waitForElementVisible(meetingLinkInput, 2)
    WebUI.verifyElementVisible(meetingLinkInput)
    WebUI.setText(meetingLinkInput, meetingLink)

    WebUI.waitForElementPresent(selectVenueButton, 2)
    WebUI.waitForElementVisible(selectVenueButton, 2)
    WebUI.verifyElementVisible(selectVenueButton)

    WebUI.waitForElementClickable(selectVenueButton, 2)
    WebUI.click(selectVenueButton)

    WebUI.waitForElementPresent(venueOption, 2)
    WebUI.waitForElementVisible(venueOption, 2)
    WebUI.waitForElementClickable(venueOption, 2)
    WebUI.click(venueOption)
    WebUI.verifyElementAttributeValue(selectVenueButton, 'aria-expanded', 'false', 5, FailureHandling.OPTIONAL)
}
finally {
    if (closeBrowserAfterTest) {
        WebUI.closeBrowser()
    }
}
