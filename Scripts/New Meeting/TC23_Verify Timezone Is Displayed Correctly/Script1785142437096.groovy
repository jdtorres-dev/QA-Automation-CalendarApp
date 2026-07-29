import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

TestObject xpathObject(String objectId, String xpath) {
    TestObject testObject = new TestObject(objectId)
    testObject.addProperty('xpath', ConditionType.EQUALS, xpath)
    return testObject
}

String lowerTextExpr = "translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')"
String lowerClassExpr = "translate(@class, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')"

TestObject timeZoneSection = xpathObject('dynamic_Timezone_Section', "//*[contains(${lowerTextExpr}, 'timezone') or contains(${lowerTextExpr}, 'time zone')]")
TestObject timeZoneLink = xpathObject('dynamic_Timezone_Link', "(//a[contains(${lowerTextExpr}, 'timezone') or contains(${lowerTextExpr}, 'time zone')] | //button[contains(${lowerTextExpr}, 'timezone') or contains(${lowerTextExpr}, 'time zone')] | //*[@role='button' and (contains(${lowerTextExpr}, 'timezone') or contains(${lowerTextExpr}, 'time zone'))])[1]")
TestObject timeZoneModal = xpathObject('dynamic_Meeting_Timezone_Modal', "//*[(@role='dialog' or contains(${lowerClassExpr}, 'modal') or contains(${lowerClassExpr}, 'dialog')) and (.//*[contains(${lowerTextExpr}, 'timezone') or contains(${lowerTextExpr}, 'time zone')])]")
TestObject useCurrentTimeZoneButton = xpathObject('dynamic_Use_Current_Timezone_Button', "(//*[(@role='dialog' or contains(${lowerClassExpr}, 'modal') or contains(${lowerClassExpr}, 'dialog'))]//button[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'use current time zone') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'use current timezone')])[1]")
TestObject clickableTimeZoneDropdown = xpathObject('dynamic_Clickable_Timezone_Dropdown', "(//*[(@role='dialog' or contains(${lowerClassExpr}, 'modal') or contains(${lowerClassExpr}, 'dialog'))]//select[not(@disabled)] | //*[(@role='dialog' or contains(${lowerClassExpr}, 'modal') or contains(${lowerClassExpr}, 'dialog'))]//*[@role='combobox' and not(@aria-disabled='true') and not(@disabled)] | //*[(@role='dialog' or contains(${lowerClassExpr}, 'modal') or contains(${lowerClassExpr}, 'dialog'))]//button[(contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'timezone') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'time zone') or contains(translate(@aria-label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'timezone') or contains(translate(@aria-label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'time zone')) and not(@disabled)])[1]")

try {
    WebUI.callTestCase(findTestCase('Calendar Tab/TC6_Validate New Meeting Button Function'), [
        ('username') : username,
        ('password') : password,
        ('appUrl') : appUrl,
        ('expectedCreateMeetingUrl') : expectedCreateMeetingUrl,
        ('closeBrowserAfterTest') : false
    ], FailureHandling.STOP_ON_FAILURE)

    WebUI.verifyMatch(WebUI.getUrl(), expectedCreateMeetingUrl + '.*', true, FailureHandling.STOP_ON_FAILURE)

    WebUI.waitForElementVisible(timeZoneSection, 15, FailureHandling.STOP_ON_FAILURE)
    WebUI.verifyElementVisible(timeZoneSection, FailureHandling.STOP_ON_FAILURE)

    WebUI.waitForElementClickable(timeZoneLink, 15, FailureHandling.STOP_ON_FAILURE)
    WebUI.scrollToElement(timeZoneLink, 5, FailureHandling.OPTIONAL)
    WebUI.click(timeZoneLink)

    WebUI.waitForElementVisible(timeZoneModal, 15, FailureHandling.STOP_ON_FAILURE)
    WebUI.verifyElementVisible(timeZoneModal, FailureHandling.STOP_ON_FAILURE)

    boolean useCurrentButtonClickable = WebUI.waitForElementClickable(useCurrentTimeZoneButton, 5, FailureHandling.OPTIONAL)
    boolean dropdownClickable = WebUI.waitForElementClickable(clickableTimeZoneDropdown, 5, FailureHandling.OPTIONAL)

    WebUI.verifyEqual(useCurrentButtonClickable || dropdownClickable, true, FailureHandling.STOP_ON_FAILURE)

    if (useCurrentButtonClickable) {
        WebUI.click(useCurrentTimeZoneButton)
    } else {
        WebUI.click(clickableTimeZoneDropdown)
    }
} finally {
    if (closeBrowserAfterTest) {
        WebUI.closeBrowser(FailureHandling.OPTIONAL)
    }
}
