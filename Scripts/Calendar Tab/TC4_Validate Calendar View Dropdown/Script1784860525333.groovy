import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Validates the Calendar view dropdown:
 * - Default selected option is Week
 * - Dropdown exposes Month and Day options
 * - Selecting Month updates the calendar UI to month/grid view
 * - Selecting Day updates the calendar UI to day/time view
 */

WebUI.callTestCase(findTestCase('Test Cases/Login/TC2_Valid Login Creds'), [
	('username') : username,
	('password') : password,
	('appUrl') : appUrl,
	('closeBrowserAfterLogin') : false
], FailureHandling.STOP_ON_FAILURE)

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Calendar_UAT/span_Calendar_App'), 20)

TestObject viewDropdownButton = new TestObject('Calendar view dropdown button')
viewDropdownButton.addProperty('xpath', ConditionType.EQUALS, "//main//button[normalize-space()='Week' or normalize-space()='Month' or normalize-space()='Day']")

TestObject weekDropdownButton = new TestObject('Week dropdown button')
weekDropdownButton.addProperty('xpath', ConditionType.EQUALS, "//main//button[normalize-space()='Week']")

TestObject monthOption = new TestObject('Month dropdown option')
monthOption.addProperty('xpath', ConditionType.EQUALS, "//main//button[normalize-space()='Month']")

TestObject dayOption = new TestObject('Day dropdown option')
dayOption.addProperty('xpath', ConditionType.EQUALS, "//main//button[normalize-space()='Day']")

TestObject monthGridViewMarker = new TestObject('Month view grid marker')
monthGridViewMarker.addProperty('xpath', ConditionType.EQUALS, "//main//*[normalize-space()='Sun']/following::*[normalize-space()='Mon']/following::*[normalize-space()='Tue']/following::*[normalize-space()='Wed']/following::*[normalize-space()='Thu']/following::*[normalize-space()='Fri']/following::*[normalize-space()='Sat']")

TestObject dayTimeViewMarker = new TestObject('Day view time marker')
dayTimeViewMarker.addProperty('xpath', ConditionType.EQUALS, "//main//*[normalize-space()='12 AM' or normalize-space()='1 AM' or normalize-space()='2 AM' or normalize-space()='3 AM']")

TestObject manyWeekDayHeadersMarker = new TestObject('Week view multiple day headers marker')
manyWeekDayHeadersMarker.addProperty('xpath', ConditionType.EQUALS, "//main//*[normalize-space()='Sun']//*[normalize-space()='19'] | //main//*[normalize-space()='Mon']//*[normalize-space()='20'] | //main//*[normalize-space()='Tue']//*[normalize-space()='21']")

// Validate default selected view is Week.
WebUI.verifyElementVisible(weekDropdownButton)
WebUI.verifyMatch(WebUI.getText(weekDropdownButton).trim(), 'Week', false)
WebUI.verifyElementVisible(dayTimeViewMarker)

// Validate dropdown options are available.
WebUI.click(weekDropdownButton)
WebUI.verifyElementVisible(monthOption)
WebUI.verifyElementVisible(dayOption)

// Select Month and validate UI changes to a month-style calendar grid.
WebUI.click(monthOption)
WebUI.waitForElementVisible(viewDropdownButton, 10)
WebUI.verifyMatch(WebUI.getText(viewDropdownButton).trim(), 'Month', false)
WebUI.verifyElementVisible(monthGridViewMarker)

// Select Day and validate UI changes to a day-style time schedule view.
WebUI.click(viewDropdownButton)
WebUI.verifyElementVisible(dayOption)
WebUI.click(dayOption)
WebUI.waitForElementVisible(viewDropdownButton, 10)
WebUI.verifyMatch(WebUI.getText(viewDropdownButton).trim(), 'Day', false)
WebUI.verifyElementVisible(dayTimeViewMarker)

WebUI.closeBrowser()