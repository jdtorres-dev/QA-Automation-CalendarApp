import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(findTestCase('Login/TC2_Valid Login Creds'), [
    ('username') : username,
    ('password') : password,
    ('appUrl') : appUrl,
    ('closeBrowserAfterLogin') : false
], FailureHandling.STOP_ON_FAILURE)

WebUI.navigateToUrl(newMeetingUrl)
WebUI.waitForElementVisible(findTestObject('Object Repository/Page_New_Meeting/new_Meeting_Form'), 15)
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/input_Meeting_Title'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/input_Start_Date'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/input_Start_Time'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/input_End_Date'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/input_End_Time'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/input_Virtual_Platform'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/input_Required_Attendees'))

String currentUrlBeforeNext = WebUI.getUrl()

WebUI.click(findTestObject('Object Repository/Page_New_Meeting/button_Next'))

WebUI.verifyMatch(WebUI.getUrl(), currentUrlBeforeNext, false)
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/button_Summary_Tab_Disabled'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/error_Title_Required'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/error_Start_Date_Required'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/error_Start_Time_Required'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/error_End_Date_Required'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/error_End_Time_Required'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/error_Virtual_Platform_Required'))
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_New_Meeting/error_Required_Attendee_Needed'))

WebUI.closeBrowser()
