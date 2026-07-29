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

try {
    // Reuse TC21 for valid login, New Meeting redirection, and valid Start/End date/time entry.
    WebUI.callTestCase(findTestCase('Test Cases/New Meeting/TC21_Verify StartDateTime and EndDateTime Field Accepts Valid Value'), 
        [('expectedCreateMeetingUrl') : expectedCreateMeetingUrl, ('password') : password, ('appUrl') : appUrl, ('username') : username
            , ('closeBrowserAfterTest') : false], FailureHandling.STOP_ON_FAILURE)

    TestObject onSiteMeetingType = findTestObject('Object Repository/Page_New_Meeting/radio_On_Site_Meeting_Type')

    TestObject selectVenueButton = findTestObject('Object Repository/Page_New_Meeting/input_Select_Venue')

    String selectedVenueName = venueName?.toString()?.trim()

    TestObject venueOption = new TestObject(selectedVenueName ? "dynamic_venueOption_${selectedVenueName}" : 'dynamic_firstVenueOption')

    if (selectedVenueName) {
        venueOption.addProperty('xpath', ConditionType.EQUALS, "//*[@role = 'option' and normalize-space(.) = ${xpathLiteral(selectedVenueName)}]")
    } else {
        venueOption.addProperty('xpath', ConditionType.EQUALS, "(//*[@role = 'option'])[0]")
    }

    WebUI.waitForElementClickable(onSiteMeetingType, 2)

    WebUI.click(onSiteMeetingType)

    WebUI.waitForElementPresent(selectVenueButton, 2)

    WebUI.waitForElementVisible(selectVenueButton, 2)

    WebUI.waitForElementClickable(selectVenueButton, 2)

    WebUI.click(selectVenueButton)

    WebUI.waitForElementPresent(venueOption, 5)

    WebUI.waitForElementVisible(venueOption, 5)

    WebUI.waitForElementClickable(venueOption, 5)

    WebUI.click(venueOption)

    WebUI.verifyElementAttributeValue(selectVenueButton, 'aria-expanded', 'false', 5, FailureHandling.OPTIONAL)
}
finally { 
    if (closeBrowserAfterTest) {
        WebUI.closeBrowser()
    }
}
