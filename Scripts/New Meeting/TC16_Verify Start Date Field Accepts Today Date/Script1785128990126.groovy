import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import java.time.LocalDate as LocalDate
import java.time.format.DateTimeFormatter as DateTimeFormatter
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCaseFactory as TestCaseFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(findTestCase('Calendar Tab/TC6_Validate New Meeting Button Function'), [('username') : username, ('password') : password
        , ('appUrl') : appUrl, ('expectedCreateMeetingUrl') : expectedCreateMeetingUrl, ('closeBrowserAfterTest') : false], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_New_Meeting/input_Start_Date'), 10)

WebUI.click(findTestObject('Object Repository/Page_New_Meeting/input_Start_Date'))

String todayDate = LocalDate.now().format(DateTimeFormatter.ofPattern('yyyy-MM-dd'))

// Set value for HTML5 type="date" input
WebUI.executeJavaScript(("document.getElementById('startDate').value='$todayDate';" + 'document.getElementById(\'startDate\').dispatchEvent(new Event(\'input\', {bubbles:true}));') + 
    'document.getElementById(\'startDate\').dispatchEvent(new Event(\'change\', {bubbles:true}));', null)

WebUI.verifyElementAttributeValue(findTestObject('Object Repository/Page_New_Meeting/input_Start_Date'), 'value', todayDate, 
    10)

WebUI.verifyElementNotPresent(findTestObject('Object Repository/Page_New_Meeting/error_Start_Date_Required'), 2)

WebUI.closeBrowser()

