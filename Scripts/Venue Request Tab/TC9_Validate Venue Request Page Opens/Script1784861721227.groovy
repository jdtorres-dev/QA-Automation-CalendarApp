import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String expectedUrl = 'https://calendar-77-uat.ap-southeast-1.elasticbeanstalk.com/venues'

try {
    WebUI.callTestCase(findTestCase('Login/TC2_Valid Login Creds'), [
        ('closeBrowserAfterLogin') : false
    ], FailureHandling.STOP_ON_FAILURE)

    WebUI.waitForElementClickable(findTestObject('Venue Request Tab/button_Venue Request'), 20)
    WebUI.click(findTestObject('Venue Request Tab/button_Venue Request'))

    WebUI.waitForPageLoad(20)

    String currentUrl = WebUI.getUrl()

    WebUI.verifyMatch(currentUrl, ".*\\/venues.*", true)

    WebUI.verifyEqual(currentUrl, expectedUrl)
} finally {
    WebUI.closeBrowser()
}
