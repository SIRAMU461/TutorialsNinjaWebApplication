package com.tutorialsninja.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

	WebDriver driver;

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
	}

	public static By MyaccountDropDown = By.xpath("//span[normalize-space()='My Account']");

	public static By RegisterBtn = By.xpath("//a[normalize-space()='Register']");

	public static By fristname = By.xpath("//input[@id='input-firstname']");

	public static By lastname = By.xpath("//input[@id='input-lastname']");

	public static By email = By.xpath("//input[@id='input-email']");

	public static By phone = By.xpath("//input[@id='input-telephone']");

	public static By password = By.xpath("//input[@id='input-password']");

	public static By confirmPassword = By.xpath("//input[@id='input-confirm']");

	public static By newsletterYes = By.cssSelector("input[value='1'][name='newsletter']");

	public static By newsletterNo = By.cssSelector("input[value='0'][name='newsletter']");

	public static By privacyagree = By.xpath("//input[@name='agree']");

	public static By Regcontiunebtn = By.xpath("//input[@value='Continue']");

	public static By accountCreatMsgBox = By.cssSelector("div[id='content'] h1");
	
	public static By createdContiuebtn = By.cssSelector(".btn.btn-primary");
	
	public static By subunsubtonewsletter = By.xpath("//a[normalize-space()='Subscribe / unsubscribe to newsletter']");
	
	public static By defNewsletterYes = By.xpath("//input[@value='1']");
	
	public static By defNewsletterNo = By.xpath("//input[@value='0']");

	public static By firstNameWarning = By.xpath("//div[contains(text(),'First Name must be between')]");
	
	public static By lastNameWarning = By.xpath("//div[contains(text(),'Last Name must be between')]");
	
	public static By emailWarning = By.xpath("//div[contains(text(),'E-Mail Address does not appear')]");
	
	public static By telephoneWarning = By.xpath("//div[contains(text(),'Telephone must be between')]");
	
	public static By passwordWarning = By.xpath("//div[contains(text(),'Password must be between')]");
	
	public static By privacyPolicyWarning = By.xpath("//div[contains(text(),'Warning: You must agree')]");

}
