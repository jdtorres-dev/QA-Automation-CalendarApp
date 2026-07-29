import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter


// ===============================
// Login and Navigate
// ===============================
WebUI.callTestCase(
	findTestCase('Test Cases/New Meeting/TC15_Verify Title Field Accepts Valid Input'),
	[
		('username') : username,
		('password') : password,
		('appUrl') : appUrl,
		('expectedCreateMeetingUrl') : expectedCreateMeetingUrl,
		('closeBrowserAfterTest') : false
	],
	FailureHandling.STOP_ON_FAILURE
)

// ===============================
// Date and Time Preparation
// ===============================
DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern('HH:mm')
DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern('yyyy-MM-dd')

String todayDate = LocalDate.now().format(dateFormatter)

LocalTime start = LocalTime.now()
		.plusHours(1)
		.withSecond(0)
		.withNano(0)

LocalTime end = start.plusHours(1)

String startTime = start.format(timeFormatter)
String endTime = end.format(timeFormatter)



// ===============================
// Objects
// ===============================
TestObject startDateField = findTestObject('Object Repository/Page_New_Meeting/input_Start_Date')
TestObject endDateField = findTestObject('Page_New_Meeting/input_End_Date')

TestObject startTimeField = findTestObject('Object Repository/Page_New_Meeting/input_Start_Time')
TestObject endTimeField = findTestObject('Page_New_Meeting/input_End_Time')

// ===============================
// Validate Meeting Form
// ===============================
WebUI.verifyElementPresent(
	findTestObject('Object Repository/Page_New_Meeting/new_Meeting_Form'),
	10
)

// ===============================
// Set Start Date
// ===============================
setHTML5Date(startDateField, 'startDate', todayDate)
WebUI.verifyElementAttributeValue(
	startDateField,
	'value',
	todayDate,
	5
)

// ===============================
// Set Start Time
// ===============================
setTime(
    findTestObject('Page_New_Meeting/input_Start_Time'),
    'startTime',
    startTime
)

// ===============================
// Set End Date
// ===============================
setHTML5Date(endDateField, 'endDate', todayDate)
WebUI.verifyElementAttributeValue(
	endDateField,
	'value',
	todayDate,
	5
)

// ===============================
// Set End Time
// ===============================
setTime(
    findTestObject('Page_New_Meeting/input_End_Time'),
    'endTime',
    endTime
)

if (closeBrowserAfterTest.toString().toBoolean()) {
	WebUI.closeBrowser()
}

// =================================================
// Reusable Methods
// =================================================
void setHTML5Date(TestObject object, String elementId, String dateValue) {
		WebUI.verifyElementPresent(object, 10)
		WebUI.executeJavaScript(
			"""
        let element = document.getElementById('${elementId}');
        let setter = Object.getOwnPropertyDescriptor(
            HTMLInputElement.prototype,
            'value'
        ).set;
        setter.call(element, '${dateValue}');
        element.dispatchEvent(new Event('input', { bubbles: true }));
        element.dispatchEvent(new Event('change', { bubbles: true }));
        element.blur();
        """,
			null
		)
		WebUI.delay(1)
	}



void setTime(TestObject object, String elementId, String timeValue) {

    WebUI.verifyElementVisible(object)
    WebUI.verifyElementClickable(object)

    WebUI.executeJavaScript("""
        let element = document.getElementById('${elementId}');

        let setter = Object.getOwnPropertyDescriptor(
            HTMLInputElement.prototype,
            'value'
        ).set;

        setter.call(element, '${timeValue}');

        element.dispatchEvent(new Event('input', { bubbles: true }));
        element.dispatchEvent(new Event('change', { bubbles: true }));
        element.blur();
    """, null)

    WebUI.verifyElementAttributeValue(
        object,
        'value',
        timeValue,
        5
    )
}