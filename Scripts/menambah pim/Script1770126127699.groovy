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

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/a_PIM'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/button_Add'))

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_First Name'), 'Jolie')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_Middle Name'), 'Felicia')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_Last Name'), 'Angel')

WebUI.uploadFile(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_oxd-file-input'), 
    'C:\\Users\\asus2\\Katalon Studio\\Orangehrm\\photo\\1742178398190.jpeg')

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/span_oxd-switch-input oxd-switch-input-active -l'))

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_oxd-input oxd-input-active'), 
    'Joliefeliciaa')

WebUI.setEncryptedText(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_oxd-input oxd-input-active_1'), 
    '/5S6MFFLcE4mlsixtc6/Tg==')

WebUI.setEncryptedText(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_oxd-input oxd-input-active_2'), 
    '/5S6MFFLcE4mlsixtc6/Tg==')

// 1. Menghasilkan angka acak (misal antara 0 sampai 9999)
int randomNumber = Math.abs(new Random().nextInt(10000))

//set kosong form employee id
WebUI.sendKeys(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_oxd-input oxd-input-focus employee id'), 
    Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_oxd-input oxd-input-focus employee id'), 
    Keys.chord(Keys.BACK_SPACE))

// 2. Masukkan ke dalam kolom input (Gunakan .toString() karena setText butuh Teks)
WebUI.setText(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_oxd-input oxd-input-focus employee id'), 
    randomNumber.toString())

boolean result = WebUI.waitForElementPresent(findTestObject('Object Repository/admin/nambah pim/nambah data job information/span_Username already exists'), 
    10)

println(result)

if (result == false) {
    WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/button_Save'))
} else {
    int randomNum12 = Math.abs(new Random().nextInt(1000))

    String username123 = 'Joliefeliciaa' + randomNum12

    WebUI.sendKeys(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active'), 
        Keys.chord(Keys.CONTROL, 'a'))

    WebUI.sendKeys(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active'), 
        Keys.chord(Keys.BACK_SPACE))

    WebUI.setText(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/input_oxd-input oxd-input-active'), 
        username123)

    WebUI.click(findTestObject('Object Repository/admin/nambah pim/Page_OrangeHRM/button_Save'))
}

WebUI.delay(30)

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/nambah data job information/input_oxd-input oxd-input-active_3'), 
    '787876756756')

WebUI.click(findTestObject('Object Repository/admin/nambah pim/div_Select_nationality'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/div_Indonesian'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/span_Female'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/button_Save_1'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/div_Select_blood_type'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/div_A'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/button_Add_1'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/div_Browse'))

WebUI.uploadFile(findTestObject('Object Repository/admin/nambah pim/input_oxd-file-input'), 'C:\\Users\\asus2\\Downloads\\foto diri\\CV-Bahasa-Indonesia-Jolie-Felicia..pdf')

WebUI.click(findTestObject('Object Repository/admin/nambah pim/button_Save_2'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/button_Save_3'))

WebUI.delay(15)

WebUI.scrollToElement(findTestObject('admin/nambah pim/a_Contact Details'), 0)

WebUI.click(findTestObject('Object Repository/admin/nambah pim/a_Contact Details'))

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active'), 'pramuka')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_2'), 'Jakarta')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_1'), 'Jakarta Timur')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_3'), '13145')

WebUI.click(findTestObject('Object Repository/admin/nambah pim/div_Select_nationality'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/div_Indonesia'))

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_4'), '021678687456465')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_5'), '085443424435')

WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_6'), 'joliefelicia@example.com')

boolean result1 = WebUI.waitForElementPresent(findTestObject('Object Repository/admin/nambah pim/span_Already exists'), 
    10)

println(result1)

if (result1 == false) {
    WebUI.click(findTestObject('Object Repository/admin/nambah pim/button_Save'))

    WebUI.acceptAlert()
} else {
    int randomNum123 = Math.abs(new Random().nextInt(1000))

    String username123 = ('Joliefeliciaa' + randomNum123) + 'example.com'

    WebUI.sendKeys(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_6'), Keys.chord(Keys.CONTROL, 
            'a'))

    WebUI.sendKeys(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_6'), Keys.chord(Keys.BACK_SPACE))

    WebUI.setText(findTestObject('Object Repository/admin/nambah pim/input_oxd-input oxd-input-active_6'), username123)

    WebUI.click(findTestObject('Object Repository/admin/nambah pim/button_Save'))
}

WebUI.scrollToElement(findTestObject('admin/nambah pim/nambah data job information/a_Job'), 0)

WebUI.click(findTestObject('admin/nambah pim/nambah data job information/a_Job'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Select_job position'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Account Assistant'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Select_job position'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_QA Engineer'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Select_job category'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Office and Clerical Workers'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Select_sub unit'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Engineering'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Select_location'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Account Assistant'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Select_employment status'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/div_Office and Clerical Workers'))

WebUI.click(findTestObject('Object Repository/admin/nambah pim/nambah data job information/button_Save'))

