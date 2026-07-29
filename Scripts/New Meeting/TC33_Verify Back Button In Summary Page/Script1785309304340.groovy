import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

Closure<TestObject> dynamicXpathObject = { String objectName, String xpath ->
    TestObject testObject = new TestObject(objectName)
    testObject.addProperty('xpath', ConditionType.EQUALS, xpath)
    return testObject
}

try {
    // Reuse TC32 to complete all required fields and navigate to the Summary page.
    WebUI.callTestCase(findTestCase('Test Cases/New Meeting/TC32_Verify Next Button With All Required Fields Completed'),
        [('searchText') : searchText, ('expectedAttendeeName') : expectedAttendeeName, ('expectedAttendeeEmail') : expectedAttendeeEmail,
            ('closeBrowserAfterTest') : false], FailureHandling.STOP_ON_FAILURE)

    TestObject backButton = dynamicXpathObject('dynamic_button_Back_Summary', "//*[self::button or @role = 'button'][normalize-space(.) = 'Back' or .//*[normalize-space(.) = 'Back']]")
    TestObject newMeetingForm = findTestObject('Object Repository/Page_New_Meeting/new_Meeting_Form')
    TestObject meetingTitleInput = findTestObject('Object Repository/Page_New_Meeting/input_Meeting_Title')
    TestObject nextButton = findTestObject('Object Repository/Page_New_Meeting/button_Next')

    WebUI.waitForElementPresent(backButton, 5)
    WebUI.waitForElementVisible(backButton, 5)
    WebUI.waitForElementClickable(backButton, 5)
    WebUI.click(backButton)

    // User should be returned to the previous New Meeting page without errors.
    WebUI.waitForElementPresent(newMeetingForm, 5)
    WebUI.waitForElementVisible(newMeetingForm, 5)
    WebUI.verifyElementVisible(newMeetingForm)

    WebUI.waitForElementPresent(meetingTitleInput, 5)
    WebUI.waitForElementVisible(meetingTitleInput, 5)
    WebUI.verifyElementVisible(meetingTitleInput)

    WebUI.waitForElementPresent(nextButton, 5)
    WebUI.waitForElementVisible(nextButton, 5)
    WebUI.verifyElementVisible(nextButton)

    WebUI.verifyElementNotPresent(backButton, 2, FailureHandling.OPTIONAL)
}
finally {
    if (closeBrowserAfterTest) {
        WebUI.closeBrowser()
    }
}
