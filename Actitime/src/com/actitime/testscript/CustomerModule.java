package com.actitime.testscript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actitime.generic.BaseClass;
import com.actitime.pom.HomePage;
import com.actitime.pom.TaskListPageCustomer;
@Listeners(com.actitime.generic.ListenerImplementation.class)
public class CustomerModule extends BaseClass {
	@Test
	public void createCustomer() throws EncryptedDocumentException, IOException {
		String custName = f.readExcelData("createCustomer", 1, 1);
		String custDescr = f.readExcelData("createCustomer", 1, 2);
		HomePage hp=new HomePage(driver);
		hp.setTasks();
		TaskListPageCustomer tlpc=new TaskListPageCustomer(driver);
		tlpc.getAddNewBtn().click();
		tlpc.getAddNewCustBtn().click();
		tlpc.getCustNameTbx().sendKeys(custName);
		tlpc.getCustDescrTbx().sendKeys(custDescr);
		tlpc.getDropdown().click();
		tlpc.getOurCompLink().click();
		tlpc.getCreateCustBtn().click();
		String msg = tlpc.getPopUpMsg().getText();
		Reporter.log(msg, true);
		Assert.assertEquals(msg, "Customer '"+custName+"' has been created");
	}
	
	@Test
	public void deleteCustomer() throws EncryptedDocumentException, IOException, InterruptedException {
		String custName = f.readExcelData("createCustomer", 1, 1);
		HomePage hp=new HomePage(driver);
		hp.setTasks();
		TaskListPageCustomer tlpc=new TaskListPageCustomer(driver);
		tlpc.getDelCustNameTbx().sendKeys(custName);
		tlpc.getCustSettingsBtn().click();
		Thread.sleep(2000);
		tlpc.getActionsBtn().click();
		tlpc.getCustDelBtn().click();
		tlpc.getDelCnfmBtn().click();
		String msg = tlpc.getPopUpMsg().getText();
		Reporter.log(msg, true);
		Assert.assertEquals(msg, "Customer '"+custName+"' has been deleted");
	}
}
