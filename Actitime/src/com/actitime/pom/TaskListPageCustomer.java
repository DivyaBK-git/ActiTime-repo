package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskListPageCustomer {
	@FindBy(xpath = "//div[text()='Add New']")
	private WebElement addNewBtn;
	
	@FindBy(xpath = "//div[text()='+ New Customer']")
	private WebElement addNewCustBtn;
	
	@FindBy(id = "customerLightBox_nameField")
	private WebElement custNameTbx;
	
	@FindBy(id = "customerLightBox_descriptionField")
	private WebElement custDescrTbx;
	
	@FindBy(id = "customerLightBox_customerSelectorPlaceholder")
	private WebElement dropdown;
	
	@FindBy(linkText = "Our Company")
	private WebElement ourCompLink;
	
	@FindBy(id = "customerLightBox_commitBtn")
	private WebElement createCustBtn;
	
	@FindBy(className = "innerHtml")
	private WebElement popUpMsg;
	
	//Below elements are to Delete customer
	@FindBy(xpath = "//input[@placeholder='Start typing name ...']")
	private WebElement delCustNameTbx;
	
	@FindBy(xpath = "//span[@class='highlightToken']/../../div[@class='editButton available']")
	private WebElement custSettingsBtn;
	
	@FindBy(xpath = "//div[contains(@class, 'edit_customer')]//div[text()='ACTIONS']")
	private WebElement actionsBtn;
	
	@FindBy(xpath = "//div[contains(@class, 'edit_customer')]//div[@class='deleteButton']")
	private WebElement custDelBtn;	
	
	@FindBy(id = "customerPanel_deleteConfirm_submitTitle")
	private WebElement delCnfmBtn;
	
	public TaskListPageCustomer(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getAddNewBtn() {
		return addNewBtn;
	}

	public WebElement getAddNewCustBtn() {
		return addNewCustBtn;
	}

	public WebElement getCustNameTbx() {
		return custNameTbx;
	}

	public WebElement getCustDescrTbx() {
		return custDescrTbx;
	}

	public WebElement getDropdown() {
		return dropdown;
	}

	public WebElement getOurCompLink() {
		return ourCompLink;
	}

	public WebElement getCreateCustBtn() {
		return createCustBtn;
	}

	public WebElement getPopUpMsg() {
		return popUpMsg;
	}

	public WebElement getDelCustNameTbx() {
		return delCustNameTbx;
	}

	public WebElement getCustSettingsBtn() {
		return custSettingsBtn;
	}

	public WebElement getActionsBtn() {
		return actionsBtn;
	}

	public WebElement getCustDelBtn() {
		return custDelBtn;
	}

	public WebElement getDelCnfmBtn() {
		return delCnfmBtn;
	}
	
}
