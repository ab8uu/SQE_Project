package com.sqa.stepdefinitions;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.junit.Assert;
import com.sqa.pages.ContactPage;
import com.sqa.utils.ExcelReader;
import com.sqa.utils.PageDriver;
import io.cucumber.java.en.*;

public class ContactSteps {

    ContactPage contactPage = new ContactPage();

    @Given("I am on the Jupiter Toys Contact page")
    public void i_am_on_the_page() {
        contactPage.navigateToContactPage();
    }

    @When("I populate the form using data from Excel row {int}")
    public void i_populate_from_excel(Integer rowNumber) throws IOException {
        String filePath = "src/test/resources/testdata/contact_data.xlsx";
        List<Map<String, String>> testData = ExcelReader.getData(filePath, "Sheet1");
        
        // Safety check for empty excel
        if (testData.isEmpty()) throw new RuntimeException("Excel file is empty!");

        String name = testData.get(rowNumber - 1).get("Name");
        String email = testData.get(rowNumber - 1).get("Email");
        String msg = testData.get(rowNumber - 1).get("Message");
        
        System.out.println("Testing with Pakistani Persona: " + name); 
        contactPage.fillForm(name, email, msg);
    }

    @When("I click the Submit button")
    public void i_click_submit() {
        contactPage.clickSubmit();
    }

    @Then("I should see a success message {string}")
    public void i_verify_message(String expectedMsg) {
        String actualMsg = contactPage.getSuccessMessage();
        Assert.assertTrue(actualMsg.contains(expectedMsg));
        // We do NOT quit driver here anymore, because we want to run multiple tests.
        // We will let the "Hooks" or end of suite handle it, or just leave it open for the demo.
        PageDriver.quitDriver(); 
    }
}