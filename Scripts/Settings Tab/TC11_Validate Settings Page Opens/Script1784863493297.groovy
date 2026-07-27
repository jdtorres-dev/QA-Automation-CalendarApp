import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String expectedSettingsUrl = 'https://calendar-77-uat.ap-southeast-1.elasticbeanstalk.com/settings'

WebUI.callTestCase(findTestCase('Login/TC2_Valid Login Creds'), [('closeBrowserAfterLogin') : false], FailureHandling.STOP_ON_FAILURE)

WebUI.waitForElementClickable(findTestObject('Settings Tab/button_Settings'), 15)
WebUI.click(findTestObject('Settings Tab/button_Settings'))

WebUI.waitForPageLoad(15)

String currentUrl = WebUI.getUrl()

WebUI.verifyEqual(currentUrl, expectedSettingsUrl)

WebUI.closeBrowser()
