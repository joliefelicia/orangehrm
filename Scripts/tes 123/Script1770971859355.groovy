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

WebUI.click(findTestObject('Object Repository/admin/nambah pim/a_Contact Details'))

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active'), 'pramuka')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_1'), 'Jakarta')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_2'), 'Jakarta')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_1'), 'Jakarta Timur')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_3'), '13145')

WebUI.click(findTestObject('Object Repository/admin/nambah pim/div_Select_nationality'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/div_Indonesia'))

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_4'), '021678687456465')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_5'), '085443424435')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_6'), 'joliefelicia@example.com')

WebUI.click(findTestObject('Object Repository/admin/nambah pim/button_Save'))

