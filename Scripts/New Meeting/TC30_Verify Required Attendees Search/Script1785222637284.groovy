import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * TC30 - Verify Required Attendees search
 * Steps:
 * 1. Reuse TC27 to open/create a valid meeting form state.
 * 2. Search Required Attendees using a dynamic valid employee name or email.
 * 3. Verify matching attendees are displayed.
 * 4. Click the matching attendee option.
 */

String xpathLiteral(String value) {
    if (value == null) {
        return "''"
    }

    if (!value.contains("'")) {
        return "'${value}'"
    }

    if (!value.contains('"')) {
        return '"' + value + '"'
    }

    return 'concat(' + value.split("'").collect { "'${it}'" }.join(', "\'", ') + ')'
}

String searchKeyword = searchText?.toString()?.trim()
String attendeeName = expectedAttendeeName?.toString()?.trim()
String attendeeEmail = expectedAttendeeEmail?.toString()?.trim()

if (!searchKeyword) {
    KeywordUtil.markFailedAndStop('searchText must not be empty.')
}

if (!attendeeName && !attendeeEmail) {
    KeywordUtil.markFailedAndStop('At least one expected attendee identifier must be provided: expectedAttendeeName or expectedAttendeeEmail.')
}

WebUI.callTestCase(findTestCase('Test Cases/New Meeting/TC27_Verify Description Field Accepts Text'), [
    ('closeBrowserAfterTest') : false
], FailureHandling.STOP_ON_FAILURE)

TestObject requiredAttendeesSearchInput = new TestObject('Required Attendees Search input')
requiredAttendeesSearchInput.addProperty('xpath', ConditionType.EQUALS, "//input[@type='text' and @placeholder='Search by name, email...']")

TestObject attendeeResultsList = new TestObject('Required Attendees results list')
attendeeResultsList.addProperty('xpath', ConditionType.EQUALS, "//input[@type='text' and @placeholder='Search by name, email...']/following::ul[1]")

String matchingOptionXpath
if (attendeeName && attendeeEmail) {
    matchingOptionXpath = "//input[@type='text' and @placeholder='Search by name, email...']/following::ul[1]//button[.//span[normalize-space()=${xpathLiteral(attendeeName)}] and .//span[normalize-space()=${xpathLiteral(attendeeEmail)}]]"
} else if (attendeeName) {
    matchingOptionXpath = "//input[@type='text' and @placeholder='Search by name, email...']/following::ul[1]//button[.//span[normalize-space()=${xpathLiteral(attendeeName)}]]"
} else {
    matchingOptionXpath = "//input[@type='text' and @placeholder='Search by name, email...']/following::ul[1]//button[.//span[normalize-space()=${xpathLiteral(attendeeEmail)}]]"
}

TestObject matchingAttendeeOption = new TestObject('Matching required attendee option')
matchingAttendeeOption.addProperty('xpath', ConditionType.EQUALS, matchingOptionXpath)

try {
    WebUI.waitForElementVisible(requiredAttendeesSearchInput, 15, FailureHandling.STOP_ON_FAILURE)
    WebUI.click(requiredAttendeesSearchInput)
    WebUI.clearText(requiredAttendeesSearchInput)
    WebUI.setText(requiredAttendeesSearchInput, searchKeyword)

    WebUI.waitForElementVisible(attendeeResultsList, 15, FailureHandling.STOP_ON_FAILURE)
    WebUI.waitForElementClickable(matchingAttendeeOption, 15, FailureHandling.STOP_ON_FAILURE)
    WebUI.verifyElementVisible(matchingAttendeeOption, FailureHandling.STOP_ON_FAILURE)
    WebUI.click(matchingAttendeeOption)

    KeywordUtil.logInfo("Clicked matching required attendee option: ${attendeeName ?: attendeeEmail}")
} finally {
    if (closeBrowserAfterTest) {
        WebUI.closeBrowser()
    }
}
