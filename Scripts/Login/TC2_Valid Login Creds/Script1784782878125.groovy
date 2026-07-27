import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')

WebUI.maximizeWindow()

try {
    WebUI.navigateToUrl(appUrl)

    if (WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Chrome_Privacy_Error/button_Advanced_PrivacyWarning'),
        3, FailureHandling.OPTIONAL)) {
        WebUI.click(findTestObject('Object Repository/Page_Chrome_Privacy_Error/button_Advanced_PrivacyWarning'), FailureHandling.OPTIONAL)

        WebUI.click(findTestObject('Object Repository/Page_Chrome_Privacy_Error/link_Proceed_Unsafe'), FailureHandling.OPTIONAL)
    }

    WebUI.waitForElementVisible(findTestObject('Object Repository/Page_77Soft_Login/input_Username'), 30)

    WebUI.setText(findTestObject('Object Repository/Page_77Soft_Login/input_Username'), username)

    WebUI.setText(findTestObject('Object Repository/Page_77Soft_Login/input_Password'), password)

    WebUI.click(findTestObject('Object Repository/Page_77Soft_Login/button_Login'))

    WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Calendar_UAT/span_Calendar_App'), 30)

    WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Calendar_UAT/span_Calendar_App'))
}
finally {
    if (closeBrowserAfterLogin.toString().toBoolean()) {
        WebUI.closeBrowser()
    }
}
