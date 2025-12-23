package com.tutorialsninja.testcases;

import com.tutorialsninja.base.BaseTest;
import com.tutorialsninja.pages.RegisterPage;

public class TS_001 extends BaseTest {

	public static void main(String[] args) {

		TS_001 obj = new TS_001();
		obj.TC_RF_001();
		obj.TC_RF_003();
		obj.TC_RF_004();
		obj.TC_RF_005();
		obj.TC_RF_006();

	}

	public void TC_RF_001() {

		/*
		 * Open the Application (http://tutorialsninja.com/demo) in any Browser // 1.
		 * Click on 'My Account' Drop menu // 2. Click on 'Register' option 3.Enter new
		 * Account Details into the Mandatory Fields (First Name, Last
		 * Name,E-Mail,Telephone, Password, Password Confirm and Privacy Policy Fields)
		 * 4.Click on 'Continue' button (ER-1) 5. Click on 'Continue' button that is
		 * displayed in the 'Account Success' page (ER-2)
		 */

		launchBrowser();
		openUrl(baseurl);
		zoomIn(-80);

		driver.findElement(RegisterPage.MyaccountDropDown).click();
		driver.findElement(RegisterPage.RegisterBtn).click();
		driver.findElement(RegisterPage.fristname).sendKeys(firstname);
		driver.findElement(RegisterPage.lastname).sendKeys(lastname);
		driver.findElement(RegisterPage.email).sendKeys(email);
		driver.findElement(RegisterPage.phone).sendKeys(phone);
		driver.findElement(RegisterPage.password).sendKeys(password);
		driver.findElement(RegisterPage.confirmPassword).sendKeys(password);
		driver.findElement(RegisterPage.privacyagree).click();
		driver.findElement(RegisterPage.Regcontiunebtn).click();
		String output_text = driver.findElement(RegisterPage.accountCreatMsgBox).getText();
		if (output_text.equalsIgnoreCase("Your Account Has Been Created!")) {
			System.out.println("TC_RF_001 Test case passed");
		} else {
			System.out.println("TC_RF_001 Test case failed");
		}
		WindowsClose();
	}

	public void TC_RF_003() {

		/*
		 * "1. Click on 'My Account' Drop menu 2. Click on 'Register' option 3. Enter
		 * new Account Details into all the Fields (First Name, Last Name,
		 * E-Mail,Telephone, Password, Password Confirm, Newsletter and Privacy Policy
		 * Fields) 4. Click on 'Continue' button (ER-1) 5. Click on 'Continue' button
		 * that is displayed in the 'Account Success' page (ER-2)"
		 * 
		 */

		email = "ramu" + System.currentTimeMillis() + System.nanoTime() + (int) (Math.random() * 10000) + "@gmail.com";

		launchBrowser();
		openUrl(baseurl);

		// RegisterPage reg = new RegisterPage(driver);
		driver.findElement(RegisterPage.MyaccountDropDown).click();
		driver.findElement(RegisterPage.RegisterBtn).click();
		driver.findElement(RegisterPage.fristname).sendKeys(firstname);
		driver.findElement(RegisterPage.lastname).sendKeys(lastname);
		driver.findElement(RegisterPage.email).sendKeys(email);
		driver.findElement(RegisterPage.phone).sendKeys(phone);
		driver.findElement(RegisterPage.password).sendKeys(password);
		driver.findElement(RegisterPage.confirmPassword).sendKeys(password);
		driver.findElement(RegisterPage.privacyagree).click();
		driver.findElement(RegisterPage.Regcontiunebtn).click();
		String url = driver.getCurrentUrl();
		String lastPart = url.substring(url.lastIndexOf("/") + 1);
		if (lastPart.equals("success")) {
			System.out.println("TC_RF_003 Test case passed");
		} else {
			System.out.println("TC_RF_003 Test case failed");
		}
		WindowsClose();
	}

	public void TC_RF_004() {

//		1. Click on 'My Account' Drop menu
//		2. Click on 'Register' option 
//		3. Don't enter anything into the fields
//		4. Click on 'Continue' button (ER-1)

		launchBrowser();
		openUrl(baseurl);

		// RegisterPage reg = new RegisterPage(driver);

		driver.findElement(RegisterPage.MyaccountDropDown).click();
		driver.findElement(RegisterPage.RegisterBtn).click();
		driver.findElement(RegisterPage.Regcontiunebtn).click();

		String fWarn = driver.findElement(RegisterPage.firstNameWarning).getText();
		String lWarn = driver.findElement(RegisterPage.lastNameWarning).getText();
		String eWarn = driver.findElement(RegisterPage.emailWarning).getText();
		String tWarn = driver.findElement(RegisterPage.telephoneWarning).getText();
		String pWarn = driver.findElement(RegisterPage.passwordWarning).getText();
		String ppWarn = driver.findElement(RegisterPage.privacyPolicyWarning).getText();

		String expectedF = "First Name must be between 1 and 32 characters!";
		String expectedL = "Last Name must be between 1 and 32 characters!";
		String expectedE = "E-Mail Address does not appear to be valid!";
		String expectedT = "Telephone must be between 3 and 32 characters!";
		String expectedP = "Password must be between 4 and 20 characters!";
		String expectedPP = "Warning: You must agree to the Privacy Policy!";

		if (fWarn.equals(expectedF) && lWarn.equals(expectedL) && eWarn.equals(expectedE) && tWarn.equals(expectedT)
				&& pWarn.equals(expectedP) && ppWarn.equals(expectedPP)) {

			System.out.println("TC_RF_004 Test case passed");

		} else {

			System.out.println("TC_RF_004 Test case failed");

		}

		WindowsClose();
	}

	public void TC_RF_005() {

//		1. Click on 'My Account' Drop menu
//		2. Click on 'Register' option 
//		3. Enter new Account Details into all the Fields (First Name, Last Name, E-Mail,Telephone, Password, Password Confirm and  Privacy Policy Fields)
//		4.Click on 'Yes' radio option for Newsletter 
//		5. Click on 'Continue' button (ER-1)
//		6. Click on 'Continue' button that is displayed in the 'Account Success' page (ER-2)
//		7. Click on 'Subscribe/unsubscribe to newsletter' option (ER-3)

		// Expected Output

//		1. User should be logged in,  taken to 'Account Succcess' page and proper details should be displayed on the page
//		2. User should be taken to 'Account' page 
//		3. 'Yes' option should be displayed as selected by default in the Newsletter page

		launchBrowser();
		openUrl(baseurl);
		email = "ramu" + System.currentTimeMillis() + System.nanoTime() + (int) (Math.random() * 10000) + "@gmail.com";
		driver.findElement(RegisterPage.MyaccountDropDown).click();
		driver.findElement(RegisterPage.RegisterBtn).click();
		driver.findElement(RegisterPage.fristname).sendKeys(firstname);
		driver.findElement(RegisterPage.lastname).sendKeys(lastname);
		driver.findElement(RegisterPage.email).sendKeys(email);
		driver.findElement(RegisterPage.phone).sendKeys(phone);
		driver.findElement(RegisterPage.password).sendKeys(password);
		driver.findElement(RegisterPage.confirmPassword).sendKeys(password);
		driver.findElement(RegisterPage.newsletterYes).click();
		driver.findElement(RegisterPage.privacyagree).click();
		driver.findElement(RegisterPage.Regcontiunebtn).click();
		String output_text = driver.findElement(RegisterPage.accountCreatMsgBox).getText();
		if (output_text.equalsIgnoreCase("Your Account Has Been Created!")) {

			driver.findElement(RegisterPage.createdContiuebtn).click();
			driver.findElement(RegisterPage.subunsubtonewsletter).click();

			boolean res = driver.findElement(RegisterPage.defNewsletterYes).isSelected();
			if (res == true) {
				System.out.println("TC_RF_005 Test case passed");
			} else {
				System.out.println("TC_RF_005 Test case failed");
			}
		} else {
			System.out.println("TC_RF_005 Test case failed");
		}
		
		WindowsClose();
	}
	
	public void TC_RF_006() {
		
//		1. Click on 'My Account' Drop menu
//		2. Click on 'Register' option 
//		3. Enter new Account Details into all the Fields (First Name, Last Name, E-Mail,Telephone, Password, Password Confirm and  Privacy Policy Fields)
//		4.Click on 'No'  radio option for Newsletter 
//		5. Click on 'Continue' button (ER-1)
//		6. Click on 'Continue' button that is displayed in the 'Account Success' page (ER-2)
//		7. Click on 'Subscribe/unsubscribe to newsletter' option (ER-3)
		
		// Expected Output
		
//		1. User should be logged in,  taken to 'Account Succcess' page and proper details should be displayed on the page
//		2. User should be taken to 'Account' page 
//		3. 'No' option should be displayed as selected by default in the Newsletter page
		
		launchBrowser();
		openUrl(baseurl);
		email = "ramu" + System.currentTimeMillis() + System.nanoTime() + (int) (Math.random() * 10000) + "@gmail.com";
		driver.findElement(RegisterPage.MyaccountDropDown).click();
		driver.findElement(RegisterPage.RegisterBtn).click();
		driver.findElement(RegisterPage.fristname).sendKeys(firstname);
		driver.findElement(RegisterPage.lastname).sendKeys(lastname);
		driver.findElement(RegisterPage.email).sendKeys(email);
		driver.findElement(RegisterPage.phone).sendKeys(phone);
		driver.findElement(RegisterPage.password).sendKeys(password);
		driver.findElement(RegisterPage.confirmPassword).sendKeys(password);
		driver.findElement(RegisterPage.newsletterNo).click();
		driver.findElement(RegisterPage.privacyagree).click();
		driver.findElement(RegisterPage.Regcontiunebtn).click();
		String output_text = driver.findElement(RegisterPage.accountCreatMsgBox).getText();
		if (output_text.equalsIgnoreCase("Your Account Has Been Created!")) {

			driver.findElement(RegisterPage.createdContiuebtn).click();
			driver.findElement(RegisterPage.subunsubtonewsletter).click();

			boolean res = driver.findElement(RegisterPage.defNewsletterNo).isSelected();
			if (res == true) {
				System.out.println("TC_RF_006 Test case passed");
			} else {
				System.out.println("TC_RF_006 Test case failed");
			}
		} else {
			System.out.println("TC_RF_006 Test case failed");
		}
		
		WindowsClose();
	}


		
	}
	
