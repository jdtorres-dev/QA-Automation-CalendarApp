import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String currentDay = new Date().format('d')
String currentMonthYear = new Date().format('MMMM yyyy')

TestObject buttonToday = createXpathObject('dynamic_button_Today', '//button[normalize-space()=\'Today\' or contains(concat(\' \', normalize-space(@class), \' \'), \' fc-today-button \') or translate(@title, \'ABCDEFGHIJKLMNOPQRSTUVWXYZ\', \'abcdefghijklmnopqrstuvwxyz\')=\'today\']')

TestObject buttonNext = createXpathObject('dynamic_button_Next_Calendar', '//button[contains(concat(\' \', normalize-space(@class), \' \'), \' fc-next-button \') or contains(@class, \'chevron-right\') or .//*[local-name()=\'svg\' and contains(@class, \'chevron-right\')] or translate(@aria-label, \'ABCDEFGHIJKLMNOPQRSTUVWXYZ\', \'abcdefghijklmnopqrstuvwxyz\')=\'next\' or translate(@title, \'ABCDEFGHIJKLMNOPQRSTUVWXYZ\', \'abcdefghijklmnopqrstuvwxyz\')=\'next\']')

TestObject calendarTitle = createXpathObject('dynamic_text_Calendar_Title', '//div[contains(concat(\' \', normalize-space(@class), \' \'), \' text-2xl \') and contains(concat(\' \', normalize-space(@class), \' \'), \' font-bold \') and contains(concat(\' \', normalize-space(@class), \' \'), \' text-base-black \')][.//span[contains(concat(\' \', normalize-space(@class), \' \'), \' font-bold \')] and .//span[contains(concat(\' \', normalize-space(@class), \' \'), \' font-normal \')]]')

TestObject todayCell = createXpathObject('dynamic_cell_Today', "//div[contains(concat(' ', normalize-space(@class), ' '), ' flex ') and contains(concat(' ', normalize-space(@class), ' '), ' text-lg ') and contains(concat(' ', normalize-space(@class), ' '), ' bg-medium-gray ') and contains(concat(' ', normalize-space(@class), ' '), ' text-white ') and contains(concat(' ', normalize-space(@class), ' '), ' rounded-sm ') and normalize-space(.)='${currentDay}']")

try {
    // Reuse TC2 for the login flow and keep the browser open for this test's calendar validation.
    WebUI.callTestCase(findTestCase('Login/TC2_Valid Login Creds'), [('appUrl') : appUrl, ('username') : username, ('password') : password
            , ('closeBrowserAfterLogin') : 'false'], FailureHandling.STOP_ON_FAILURE)

    WebUI.waitForElementVisible(calendarTitle, 30)

    WebUI.waitForElementClickable(buttonToday, 30)

    WebUI.waitForElementClickable(buttonNext, 30)

    // Move away from the current calendar period so clicking Today produces a verifiable state change.
    WebUI.click(buttonNext)

    WebUI.delay(1)

    WebUI.click(buttonToday)

    WebUI.delay(1)

    WebUI.waitForElementVisible(calendarTitle, 30)

    String titleAfterToday = WebUI.getText(calendarTitle).replaceAll('\\s+', ' ').trim()

    // Validate that Today returns the calendar to the current month/year and highlights today's date.
    WebUI.verifyMatch(titleAfterToday, ".*${currentMonthYear}.*", true)

    WebUI.waitForElementVisible(todayCell, 30)

    WebUI.verifyElementVisible(todayCell)
}
finally {
    WebUI.closeBrowser()
}

TestObject createXpathObject(String objectId, String xpath) {
    TestObject testObject = new TestObject(objectId)

    testObject.addProperty('xpath', ConditionType.EQUALS, xpath)

    return testObject
}
