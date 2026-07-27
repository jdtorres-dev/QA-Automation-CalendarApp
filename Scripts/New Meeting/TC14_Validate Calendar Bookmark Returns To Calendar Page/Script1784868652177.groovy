import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(findTestCase('Login/TC2_Valid Login Creds'), [('username') : username, ('password') : password, ('appUrl') : appUrl, ('closeBrowserAfterLogin') : false], FailureHandling.STOP_ON_FAILURE)

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Calendar_UAT/button_New_Meeting'), 15)
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Calendar_UAT/button_New_Meeting'), 15)
WebUI.click(findTestObject('Object Repository/Page_Calendar_UAT/button_New_Meeting'))

WebUI.waitForPageLoad(15)
WebUI.waitForElementVisible(findTestObject('Object Repository/Page_New_Meeting/new_Meeting_Form'), 15)
WebUI.verifyMatch(WebUI.getUrl(), expectedNewMeetingUrlPattern, true)

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_New_Meeting/link_Calendar_Bookmark'), 15)
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_New_Meeting/link_Calendar_Bookmark'), 15)
WebUI.click(findTestObject('Object Repository/Page_New_Meeting/link_Calendar_Bookmark'))

WebUI.waitForPageLoad(15)
WebUI.verifyMatch(WebUI.getUrl(), expectedCalendarUrlPattern, true)
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Calendar_UAT/calendar_UAT_Page_Marker'))

WebUI.closeBrowser()
