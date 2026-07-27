import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * Validates the Show work week toggle button.
 * - Reuses Login/TC2_Valid Login Creds and keeps the browser open.
 * - Verifies the button is visible/clickable.
 * - Captures the calendar/button UI state before and after clicking.
 * - Passes when the click produces a visible calendar UI/function change, such as
 *   weekend columns hidden/shown, weekday header count changed, or button class changed.
 */

Map loginVariables = [
    ('username')              : username,
    ('password')              : password,
    ('appUrl')                : appUrl,
    ('closeBrowserAfterLogin'): false
]

try {
    WebUI.callTestCase(findTestCase('Login/TC2_Valid Login Creds'), loginVariables, FailureHandling.STOP_ON_FAILURE)

    WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Calendar_UAT/span_Calendar_App'), 30)
    WebUI.waitForElementClickable(findTestObject('Object Repository/Page_Calendar_UAT/button_Show_Work_Week'), 30)

    String stateScript = '''
        const button = document.evaluate("//button[.//*[local-name()='svg' and contains(concat(' ', normalize-space(@class), ' '), ' lucide-sliders-horizontal ')]]", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;
        const bodyText = document.body.innerText || '';
        const headers = Array.from(document.querySelectorAll('div, span, th, button'))
            .map(e => (e.innerText || e.textContent || '').trim())
            .filter(t => /^(Sun|Mon|Tue|Wed|Thu|Fri|Sat|Sunday|Monday|Tuesday|Wednesday|Thursday|Friday|Saturday)$/i.test(t));
        const uniqueHeaders = Array.from(new Set(headers.map(t => t.substring(0, 3).toLowerCase())));
        const weekendVisible = /\b(Sun|Sunday|Sat|Saturday)\b/i.test(bodyText);

        return JSON.stringify({
            buttonClass: button ? button.className : '',
            weekdayHeaderCount: uniqueHeaders.length,
            weekdayHeaders: uniqueHeaders.sort().join(','),
            weekendVisible: weekendVisible,
            calendarTextLength: bodyText.length
        });
    '''

    String beforeState = WebUI.executeJavaScript(stateScript, null)
    WebUI.comment('Before Show work week toggle: ' + beforeState)

    WebUI.click(findTestObject('Object Repository/Page_Calendar_UAT/button_Show_Work_Week'))
    WebUI.delay(1)

    String afterState = WebUI.executeJavaScript(stateScript, null)
    WebUI.comment('After Show work week toggle: ' + afterState)

    WebUI.verifyNotEqual(afterState, beforeState, FailureHandling.STOP_ON_FAILURE)

    WebUI.click(findTestObject('Object Repository/Page_Calendar_UAT/button_Show_Work_Week'))
    WebUI.delay(1)

    String restoredState = WebUI.executeJavaScript(stateScript, null)
    WebUI.comment('After toggling Show work week again: ' + restoredState)

    WebUI.verifyNotEqual(restoredState, afterState, FailureHandling.STOP_ON_FAILURE)
}
finally {
    WebUI.closeBrowser()
}
