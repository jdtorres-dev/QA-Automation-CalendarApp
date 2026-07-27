import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebDriver

WebUI.openBrowser('')
WebUI.maximizeWindow()

try {
    WebUI.navigateToUrl(loginUrl)

    WebUI.waitForElementVisible(findTestObject('Object Repository/Page_77Soft_Login/input_Username'), 20)
    WebUI.setText(findTestObject('Object Repository/Page_77Soft_Login/input_Username'), username)
    WebUI.setText(findTestObject('Object Repository/Page_77Soft_Login/input_Password'), password)
    WebUI.click(findTestObject('Object Repository/Page_77Soft_Login/button_Login'))

    WebUI.waitForPageLoad(30, FailureHandling.OPTIONAL)

    // Some target environments show Chrome's certificate warning after login.
    if (WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Chrome_Privacy_Error/button_Advanced_PrivacyWarning'), 3, FailureHandling.OPTIONAL)) {
        WebUI.click(findTestObject('Object Repository/Page_Chrome_Privacy_Error/button_Advanced_PrivacyWarning'))
        if (WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Chrome_Privacy_Error/link_Proceed_Unsafe'), 5, FailureHandling.OPTIONAL)) {
            WebUI.click(findTestObject('Object Repository/Page_Chrome_Privacy_Error/link_Proceed_Unsafe'))
            WebUI.waitForPageLoad(30, FailureHandling.OPTIONAL)
        }
    }

    WebUI.waitForElementClickable(findTestObject('Object Repository/Page_SevenSevenPortal_Home/button_Calendar_UAT'), 30)
    WebUI.click(findTestObject('Object Repository/Page_SevenSevenPortal_Home/button_Calendar_UAT'))

    WebUI.waitForPageLoad(30, FailureHandling.OPTIONAL)

    // Calendar_UAT may redirect in a new browser tab/window. Katalon keeps checking the
    // original window unless we switch to the handle whose URL contains the expected URL.
    WebDriver driver = DriverFactory.getWebDriver()
    boolean calendarWindowFound = false

    for (int retry = 0; retry < 30 && !calendarWindowFound; retry++) {
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle)
            String currentUrl = driver.getCurrentUrl()
            WebUI.comment('Checking browser window URL: ' + currentUrl)

            if (currentUrl != null && currentUrl.startsWith(expectedCalendarUrl)) {
                calendarWindowFound = true
                break
            }
        }

        if (!calendarWindowFound) {
            WebUI.delay(1)
        }
    }

    String actualUrl = WebUI.getUrl()
    WebUI.comment('Final Calendar URL: ' + actualUrl)

    WebUI.verifyEqual(calendarWindowFound, true)
    WebUI.verifyEqual(actualUrl.startsWith(expectedCalendarUrl), true)
} finally {
    WebUI.closeBrowser()
}
