import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.click(findTestObject('Object Repository/Page_Basket/btn_Proceed to Checkout'))

WebUI.setText(findTestObject('Page_Checkout/textField_billingFirstName'), FirstName)

WebUI.setText(findTestObject('Page_Checkout/textField_billingLastName'), LastName)

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingCompany'), CompanyName)

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingEmail'), EmailAddress)

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingPhone'), Phone)

WebUI.click(findTestObject('Page_Checkout/btn_country'))

WebUI.setText(findTestObject('Page_Checkout/textField_country'), Country)

WebUI.sendKeys(findTestObject('Page_Checkout/textField_country'), Keys.chord(Keys.ENTER))

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingAddress'), Address)

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingCity'), TownCity)

WebUI.click(findTestObject('Page_Checkout/btn_state'))

WebUI.setText(findTestObject('Page_Checkout/textField_province'), Province)

WebUI.sendKeys(findTestObject('Page_Checkout/textField_province'), Keys.chord(Keys.ENTER))

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingPostcode'), Postcode)

switch (PayMethod) {
    case 'Direct Bank Transfer':
        WebUI.click(findTestObject('Page_Checkout/radio_Direct Bank Transfer'))

        break
    case 'Check Payments':
        WebUI.click(findTestObject('Page_Checkout/radio_Check Payments'))

        break
    case 'Cash on Delivery':
        WebUI.click(findTestObject('Page_Checkout/radio_Cash on Delivery'))

        break
    case 'PayPal Express Checkout':
        WebUI.click(findTestObject('Page_Checkout/radio_PayPal Express Checkout'))

        break
}

WebUI.click(findTestObject('Object Repository/Page_Checkout/btn_placeOrder'))

WebUI.waitForElementPresent(findTestObject('Page_Checkout/text_Thank you. Your order has been received'), 20)

WebUI.verifyTextPresent('Thank you. Your order has been received.', false)

switch (PayMethod) {
    case 'Direct Bank Transfer':
        WebUI.verifyElementText(findTestObject('Page_Checkout/text_payment method'), PayMethod)

        break
    case 'Check Payments':
        WebUI.verifyElementText(findTestObject('Page_Checkout/text_payment method'), PayMethod)

        break
    case 'Cash on Delivery':
        WebUI.verifyElementText(findTestObject('Page_Checkout/text_payment method'), PayMethod)

        break
    case 'PayPal Express Checkout':
        WebUI.verifyElementText(findTestObject('Page_Checkout/text_payment method'), PayMethod)

        break
}

