import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import org.openqa.selenium.WebElement

import java.util.Arrays

TestObject byXpath(String objectName, String xpath) {
    TestObject object = new TestObject(objectName)
    object.addProperty('xpath', ConditionType.EQUALS, xpath)
    return object
}

TestObject toolbarButton(String objectName, List<String> labelsOrCommands) {
    String conditions = labelsOrCommands.collect { String value ->
        String lowerValue = value.toLowerCase()
        return "contains(translate(normalize-space(@aria-label), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '${lowerValue}')" +
            " or contains(translate(normalize-space(@title), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '${lowerValue}')" +
            " or contains(translate(normalize-space(@data-command), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '${lowerValue}')" +
            " or contains(translate(normalize-space(@data-testid), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '${lowerValue}')" +
            " or translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')='${lowerValue}'"
    }.join(' or ')

    return byXpath(objectName, "(//button[${conditions}] | //*[@role='button' and (${conditions})] | //*[self::span or self::i][ancestor::button and (${conditions})]/ancestor::button)[1]")
}

TestObject fontStyleControl() {
    // The font style dropdown has options: Sans Serif, Serif, Monospace. It has no stable name/aria-label, so locate it by its options.
    return byXpath('dynamic_Description_Toolbar_Font_Style_Control', "(//select[option[normalize-space(.)='Sans Serif'] and option[@value='serif'] and option[@value='monospace']])[1]")
}

TestObject fontSizeControl() {
    // The font size dropdown has options: Size, 8pt, 9pt, ... 48pt. It has no stable name/aria-label, so locate it by its options.
    return byXpath('dynamic_Description_Toolbar_Font_Size_Control', "(//select[option[normalize-space(.)='Size'] and option[@value='18pt'] and option[@value='48pt']])[1]")
}

void selectAllDescriptionContent(TestObject descriptionField) {
    WebElement element = WebUI.findWebElement(descriptionField, 10)
    String script = """
        const el = arguments[0];
        const editor = el.isContentEditable ? el : (el.closest('[contenteditable=true]') || el);
        editor.focus();
        if (editor.isContentEditable) {
            const range = document.createRange();
            range.selectNodeContents(editor);
            const selection = window.getSelection();
            selection.removeAllRanges();
            selection.addRange(range);
        } else if (typeof editor.select === 'function') {
            editor.select();
        }
    """
    WebUI.executeJavaScript(script, Arrays.asList(element))
}

Map getDescriptionFormatting(TestObject descriptionField) {
    WebElement element = WebUI.findWebElement(descriptionField, 10)
    String script = """
        const el = arguments[0];
        const target = el.isContentEditable ? el : (el.closest('[contenteditable=true]') || el);
        const computed = window.getComputedStyle(target);
        const html = target.innerHTML || target.value || '';
        const plain = target.innerText || target.value || '';
        const lowerHtml = String(html).toLowerCase();
        return {
            tagName: target.tagName,
            html: html,
            plainText: plain,
            fontWeight: computed.fontWeight,
            fontStyle: computed.fontStyle,
            fontFamily: computed.fontFamily,
            textDecoration: computed.textDecorationLine || computed.textDecoration || '',
            fontSize: computed.fontSize,
            isBold: /<(strong|b)(\\s|>)/i.test(html) || /font-weight\\s*:\\s*(bold|[6-9]00)/i.test(html) || parseInt(computed.fontWeight, 10) >= 600,
            isItalic: /<(em|i)(\\s|>)/i.test(html) || /font-style\\s*:\\s*italic/i.test(html) || computed.fontStyle === 'italic',
            isUnderline: /<u(\\s|>)/i.test(html) || /text-decoration[^;]*underline/i.test(html) || String(computed.textDecorationLine || computed.textDecoration || '').includes('underline'),
            hasSerif: lowerHtml.includes('font-family') && lowerHtml.includes('serif'),
            has18pt: lowerHtml.includes('18pt') || lowerHtml.includes('24px') || lowerHtml.includes('font-size: 18')
        };
    """
    return (Map) WebUI.executeJavaScript(script, Arrays.asList(element))
}

boolean clickIfPresent(TestObject object, int timeout = 5) {
    if (WebUI.waitForElementPresent(object, timeout, FailureHandling.OPTIONAL)) {
        WebUI.scrollToElement(object, timeout, FailureHandling.OPTIONAL)
        WebUI.click(object)
        return true
    }
    return false
}

void selectDropdownValue(TestObject dropdown, String valueToSelect, String fieldName) {
    if (!WebUI.waitForElementPresent(dropdown, 10, FailureHandling.OPTIONAL)) {
        KeywordUtil.markFailedAndStop("Description toolbar ${fieldName} dropdown was not found.")
    }

    WebUI.scrollToElement(dropdown, 10, FailureHandling.OPTIONAL)
    WebUI.selectOptionByValue(dropdown, valueToSelect, false, FailureHandling.STOP_ON_FAILURE)

    WebElement dropdownElement = WebUI.findWebElement(dropdown, 10)
    String selectedValue = dropdownElement.getAttribute('value')
    if (selectedValue != valueToSelect) {
        KeywordUtil.markFailedAndStop("Description toolbar ${fieldName} dropdown did not select '${valueToSelect}'. Actual selected value: '${selectedValue}'")
    }
}

try {
    // Reuse TC27 for valid login, New Meeting setup, virtual meeting details, and description entry.
    WebUI.callTestCase(findTestCase('Test Cases/New Meeting/TC27_Verify Description Field Accepts Text'),
        [('expectedCreateMeetingUrl') : expectedCreateMeetingUrl, ('meetingLink') : meetingLink, ('password') : password,
            ('closeBrowserAfterTest') : false, ('meetingDescription') : meetingDescription, ('appUrl') : appUrl,
            ('virtualPlatformName') : virtualPlatformName, ('meetingLinkOption') : meetingLinkOption,
            ('isSelectedPlatformConnected') : isSelectedPlatformConnected, ('username') : username], FailureHandling.STOP_ON_FAILURE)

    TestObject descriptionField = findTestObject('Object Repository/Page_New_Meeting/textarea_Meeting_Description')
    WebUI.waitForElementVisible(descriptionField, 10)
    WebUI.scrollToElement(descriptionField, 10)
    WebUI.click(descriptionField)

    TestObject boldButton = toolbarButton('dynamic_Description_Toolbar_Bold', ['bold'])
    TestObject italicButton = toolbarButton('dynamic_Description_Toolbar_Italic', ['italic'])
    TestObject underlineButton = toolbarButton('dynamic_Description_Toolbar_Underline', ['underline'])
    TestObject fontStyleDropdown = fontStyleControl()
    TestObject fontSizeDropdown = fontSizeControl()

    selectAllDescriptionContent(descriptionField)
    if (!clickIfPresent(boldButton, 10)) {
        KeywordUtil.markFailedAndStop('Description toolbar Bold button was not found.')
    }

    selectAllDescriptionContent(descriptionField)
    if (!clickIfPresent(italicButton, 10)) {
        KeywordUtil.markFailedAndStop('Description toolbar Italic button was not found.')
    }

    selectAllDescriptionContent(descriptionField)
    if (!clickIfPresent(underlineButton, 10)) {
        KeywordUtil.markFailedAndStop('Description toolbar Underline button was not found.')
    }

    selectAllDescriptionContent(descriptionField)
    selectDropdownValue(fontStyleDropdown, 'serif', 'Font Style')

    selectAllDescriptionContent(descriptionField)
    selectDropdownValue(fontSizeDropdown, '18pt', 'Font Size')

    WebUI.delay(1)
    Map formattingAfter = getDescriptionFormatting(descriptionField)

    if (!((Boolean) formattingAfter.isBold)) {
        KeywordUtil.markFailedAndStop("Bold formatting was not applied correctly. Formatting state: ${formattingAfter}")
    }

    if (!((Boolean) formattingAfter.isItalic)) {
        KeywordUtil.markFailedAndStop("Italic formatting was not applied correctly. Formatting state: ${formattingAfter}")
    }

    if (!((Boolean) formattingAfter.isUnderline)) {
        KeywordUtil.markFailedAndStop("Underline formatting was not applied correctly. Formatting state: ${formattingAfter}")
    }

    if (!((Boolean) formattingAfter.hasSerif) && !formattingAfter.fontFamily?.toString()?.toLowerCase()?.contains('serif')) {
        KeywordUtil.markFailedAndStop("Font Style formatting was not applied correctly. Expected font family to contain 'serif'. Formatting state: ${formattingAfter}")
    }

    if (!((Boolean) formattingAfter.has18pt) && formattingAfter.fontSize != '24px') {
        KeywordUtil.markFailedAndStop("Font Size formatting was not applied correctly. Expected 18pt/24px formatting. Formatting state: ${formattingAfter}")
    }

    KeywordUtil.markPassed('Description formatting toolbar applied Bold, Italic, Underline, Font Style, and Font Size formatting correctly.')
}
finally {
    if (closeBrowserAfterTest?.toString()?.equalsIgnoreCase('true')) {
        WebUI.closeBrowser()
    }
}
