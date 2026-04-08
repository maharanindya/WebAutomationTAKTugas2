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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://practice.automationtesting.in/')

WebUI.click(findTestObject('null'))

WebUI.click(findTestObject('null'))

WebUI.setText(findTestObject('null'), 
    '3')

WebUI.click(findTestObject('null'))

WebUI.click(findTestObject('null'))

WebUI.click(findTestObject('Object Repository/Page_Basket/btn_Proceed to Checkout'))

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingFirstName'), 'Maharani')

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingLastName'), 'Anindya')

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingCompany'), 
    '')

WebUI.click(findTestObject('Object Repository/Page_Checkout/textField_billingCompany'))

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingEmail'), 'maharanianindya@gmail.com')

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingPhone'), '081814171915')

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingAddress'), 'Jalan raya bogor')

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingCity'), 'Bogor')

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingAddress'), 'Jalan Raya Bogor')

WebUI.setText(findTestObject('Object Repository/Page_Checkout/textField_billingPostcode'), '16912')

WebUI.click(findTestObject('Object Repository/Page_Checkout/btn_placeOrder'))

WebUI.click(findTestObject('null'))

WebUI.closeBrowser()

