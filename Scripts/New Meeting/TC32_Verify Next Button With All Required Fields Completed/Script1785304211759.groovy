import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Verify Next button with all required fields completed.
 * Reuse TC30 to open New Meeting, complete prior mandatory fields, and search Required Attendees.
 */
try {
    WebUI.callTestCase(findTestCase('Test Cases/New Meeting/TC30_Verify Required Attendees Search'), [
        ('searchText') : searchText,
        ('expectedAttendeeName') : expectedAttendeeName,
        ('expectedAttendeeEmail') : expectedAttendeeEmail,
        ('closeBrowserAfterTest') : false
    ], FailureHandling.STOP_ON_FAILURE)

    TestObject attendeeOption = new TestObject('dynamic_Required_Attendee_Option')
    attendeeOption.addProperty('xpath', ConditionType.EQUALS,
        "//*[contains(normalize-space(.), '${expectedAttendeeName}') or contains(normalize-space(.), '${expectedAttendeeEmail}')]" +
        "[self::li or self::div or self::span or self::button or ancestor::*[contains(@class,'option') or contains(@class,'menu') or contains(@class,'list')]][1]")

    WebUI.waitForElementVisible(attendeeOption, 15)
    WebUI.click(attendeeOption)

    WebUI.waitForElementClickable(findTestObject('Object Repository/Page_New_Meeting/button_Next'), 15)
    WebUI.click(findTestObject('Object Repository/Page_New_Meeting/button_Next'))

    TestObject summaryPageMarker = new TestObject('dynamic_Summary_Page_Marker')
    summaryPageMarker.addProperty('xpath', ConditionType.EQUALS,
        "//*[normalize-space()='Summary' or contains(normalize-space(), 'Summary')]" +
        "[self::h1 or self::h2 or self::h3 or self::button or self::span or self::div]")

    WebUI.waitForPageLoad(30)
    WebUI.waitForElementVisible(summaryPageMarker, 15)
    WebUI.verifyElementVisible(summaryPageMarker)
} finally {
    if (closeBrowserAfterTest) {
        WebUI.closeBrowser()
    }
}
