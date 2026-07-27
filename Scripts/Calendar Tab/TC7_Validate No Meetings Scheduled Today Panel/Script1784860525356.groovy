import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement

TestObject xpathObject(String objectName, String xpath) {
    TestObject testObject = new TestObject(objectName)
    testObject.addProperty('xpath', ConditionType.EQUALS, xpath)
    return testObject
}

WebUI.callTestCase(findTestCase('Login/TC2_Valid Login Creds'), [
    ('username') : username,
    ('password') : password,
    ('appUrl') : appUrl,
    ('closeBrowserAfterLogin') : false
], FailureHandling.STOP_ON_FAILURE)

TestObject scheduledTodayPanel = xpathObject('Scheduled Today Panel', "//div[.//h2[normalize-space()='Scheduled Today']]")
TestObject scheduledTodayHeader = xpathObject('Scheduled Today Header', "//h2[normalize-space()='Scheduled Today']")
TestObject noMeetingsMessage = xpathObject('No Meetings Scheduled Today Message', "//div[.//h2[normalize-space()='Scheduled Today']]//p[normalize-space()='No meetings scheduled today.']")

WebUI.waitForElementVisible(scheduledTodayPanel, 15)
WebUI.verifyElementVisible(scheduledTodayHeader)
WebUI.verifyElementText(scheduledTodayHeader, 'Scheduled Today')
WebUI.verifyElementVisible(noMeetingsMessage)
WebUI.verifyElementText(noMeetingsMessage, 'No meetings scheduled today.')

WebUI.closeBrowser()
