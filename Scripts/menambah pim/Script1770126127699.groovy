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

WebUI.setText(findTestObject('Object Repository/admin/input_Username'), 'admin')

WebUI.setText(findTestObject('Object Repository/admin/input_Password'), 'admin123')

WebUI.click(findTestObject('Object Repository/admin/button_Login'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/a_PIM'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/button_Add'))

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_First Name'), 'Jolie')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_Middle Name'), 'Felicia')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_Last Name'), 'Angel')

WebUI.uploadFile(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-file-input'), 'C:\\Users\\asus2\\Katalon Studio\\Orangehrm\\photo\\1742178398190.jpeg')

WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/span_oxd-switch-input oxd-switch-input-active -l'))

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active'), 'Joliefeliciaa')

WebUI.setEncryptedText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_1'), 
    '/5S6MFFLcE4mlsixtc6/Tg==')

WebUI.setEncryptedText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_2'), 
    '/5S6MFFLcE4mlsixtc6/Tg==')


	// 1. Menghasilkan angka acak (misal antara 0 sampai 9999)
	int randomNumber = Math.abs(new Random().nextInt(10000))
	
	//set kosong form employee id
	WebUI.sendKeys(findTestObject('admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-focus employee id'),
		Keys.chord(Keys.CONTROL, 'a'))
	
	WebUI.sendKeys(findTestObject('admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-focus employee id'),
		Keys.chord(Keys.BACK_SPACE))
	
	// 2. Masukkan ke dalam kolom input (Gunakan .toString() karena setText butuh Teks)
	WebUI.setText(findTestObject('admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-focus employee id'), randomNumber.toString())


boolean result = WebUI.waitForElementPresent(findTestObject('admin/nambah pim/Page_OrangeHRM/span_Username already exists'), 
    10)

println(result)

if (result == false) {
    WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/button_Save'))
} else {
	int randomNum12 = Math.abs(new Random().nextInt(1000))
	String username123 = "Joliefeliciaa" + randomNum12
	
	WebUI.sendKeys(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active'),
		Keys.chord(Keys.CONTROL, 'a'))
	
	WebUI.sendKeys(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active'),
		Keys.chord(Keys.BACK_SPACE))
	
	WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active'), username123)

    WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/button_Save'))
}


WebUI.delay(30)

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_3'), '787876756756')

//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_yyyy-dd-mm'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_12'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Indonesian'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_1'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Single'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_30'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/span_Female'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/button_Save_1'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_2'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_A'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/button_Save_2'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/a_Contact Details'))
//
//WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_4'), 'Pramuka Raya')
//
//WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_5'), 'Jakarta')
//
//WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_6'), '13145')
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_3'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Indonesia'))
//
//WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_7'), 'jakarta Timur')
//
//WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_8'), '0856576879879')
//
//WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_9'), 'joliefeliciaa@example.com')
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/button_Save'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/a_Emergency Contacts'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/a_Dependents'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/a_Immigration'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/a_Job'))
//
//WebUI.doubleClick(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_yyyy-dd-mm_2'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_yyyy-dd-mm_2'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_3'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_4'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Account Assistant'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_5'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/span_Craft Workers'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_6'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Account Assistant'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_7'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Account Assistant'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_8'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Full-Time Permanent'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/button_Save'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/a_Salary'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/button_Add_1'))
//
//WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_10'), '6000000')
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_4'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Grade 1'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_9'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Monthly'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Select_10'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/div_Grade 1'))
//
//WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active_6'), '50000')
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/button_Save'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/a_Report-to'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/a_Qualifications'))
//
//WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/a_Memberships'))

