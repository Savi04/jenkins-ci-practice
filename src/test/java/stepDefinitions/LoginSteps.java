package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    @Given("user is on login page")
    public void user_is_on_login_page() {
        System.out.println("User is on login page");
    }

    @When("user enters username and password")
    public void user_enters_username_and_password() {
        System.out.println("User enters username and password");
    }

    @Then("login should be successful")
    public void login_should_be_successful() {
        System.out.println("Login successful");
    }
}