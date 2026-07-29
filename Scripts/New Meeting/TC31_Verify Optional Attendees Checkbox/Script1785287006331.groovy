import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(findTestCase('New Meeting/TC27_Verify Description Field Accepts Text'), [('closeBrowserAfterTest') : false], FailureHandling.STOP_ON_FAILURE)

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_New_Meeting/input_Required_Attendees'), 10)
WebUI.click(findTestObject('Object Repository/Page_New_Meeting/input_Required_Attendees'))
WebUI.setText(findTestObject('Object Repository/Page_New_Meeting/input_Required_Attendees'), requiredAttendeeSearchText)

TestObject firstRequiredAttendeeOption = new TestObject('dynamic_first_required_attendee_option')
firstRequiredAttendeeOption.addProperty('xpath', ConditionType.EQUALS, "(//div[@role='listbox']//div[@role='option' and normalize-space(.) != ''] | //ul[@role='listbox']//li[@role='option' and normalize-space(.) != ''] | //*[@role='option' and normalize-space(.) != ''])[1]")

WebUI.waitForElementClickable(firstRequiredAttendeeOption, 10)
WebUI.click(firstRequiredAttendeeOption)

TestObject selectedRequiredAttendee = new TestObject('dynamic_selected_required_attendee')
selectedRequiredAttendee.addProperty('xpath', ConditionType.EQUALS, "//label[normalize-space()='Required Attendees']/following-sibling::div[1]//*[contains(normalize-space(.), '${expectedAttendeeName}') or contains(normalize-space(.), '${expectedAttendeeEmail}')]")
WebUI.verifyElementPresent(selectedRequiredAttendee, 10)

WebUI.waitForElementClickable(findTestObject('Object Repository/Page_New_Meeting/checkbox_Add_Optional_Attendees'), 10)
WebUI.click(findTestObject('Object Repository/Page_New_Meeting/checkbox_Add_Optional_Attendees'))

WebUI.verifyElementChecked(findTestObject('Object Repository/Page_New_Meeting/checkbox_Add_Optional_Attendees'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/Page_New_Meeting/input_Optional_Attendees'), 10)

WebUI.click(findTestObject('Object Repository/Page_New_Meeting/input_Optional_Attendees'))
WebUI.setText(findTestObject('Object Repository/Page_New_Meeting/input_Optional_Attendees'), searchText)

TestObject expectedOptionalAttendeeOption = new TestObject('dynamic_expected_optional_attendee_option')
expectedOptionalAttendeeOption.addProperty('xpath', ConditionType.EQUALS, "//*[contains(normalize-space(.), '${expectedAttendeeName}') or contains(normalize-space(.), '${expectedAttendeeEmail}')]")
WebUI.verifyElementPresent(expectedOptionalAttendeeOption, 10)

if (closeBrowserAfterTest.toString().toBoolean()) {
    WebUI.closeBrowser()
}
