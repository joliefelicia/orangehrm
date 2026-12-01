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

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.setText(findTestObject('admin/input_Username'), username)

WebUI.setText(findTestObject('admin/input_Password'), password)

WebUI.click(findTestObject('admin/button_Login'))

WebUI.click(findTestObject('claim/a_Claim'))

WebUI.click(findTestObject('Object Repository/claim/button_Assign Claim'))

WebUI.setText(findTestObject('Object Repository/claim/input_Type for hints'), 'r')

WebUI.click(findTestObject('Object Repository/claim/div_Ravi M B'))

WebUI.click(findTestObject('Object Repository/claim/div_Select'))

WebUI.click(findTestObject('claim/div_Accommodation'))

WebUI.click(findTestObject('Object Repository/claim/div_Select_1'))

WebUI.click(findTestObject('claim/div_Accommodation'))

WebUI.setText(findTestObject('claim/textarea_oxd-textarea oxd-textarea-active oxd-te'), 'done')

WebUI.click(findTestObject('claim/button_Create'))

