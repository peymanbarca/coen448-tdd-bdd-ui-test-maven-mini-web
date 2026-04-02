package com.capstone.discovery.bdd;

import com.capstone.discovery.model.Capstone;
import com.capstone.discovery.service.CapstoneService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StepDefinitions {

    private final CapstoneService service = new CapstoneService();
    private List<Capstone> results;

    @Given("the capstone discovery service is loaded")
    public void the_capstone_discovery_service_is_loaded() {
        service.loadCapstones("/capstones.csv");
    }

    @When("I search for {string}")
    public void i_search_for(String query) {
        results = service.search(query);
    }

    @Then("I should see at least {int} result")
    public void i_should_see_at_least_result(Integer minResults) {
        assertTrue(results.size() >= minResults);
    }

    @Then("I should see {int} result")
    public void i_should_see_result(Integer expectedResults) {
        assertEquals(expectedResults, results.size());
    }

    @Then("I should see {int} results")
    public void i_should_see_results(Integer expectedResults) {
        assertEquals(expectedResults, results.size());
    }

    @Then("the title should contain {string}")
    public void the_title_should_contain(String expectedTitlePart) {
        assertTrue(results.get(0).title().contains(expectedTitlePart));
    }

    @Then("the author should be {string}")
    public void the_author_should_be(String expectedAuthor) {
        assertEquals(expectedAuthor, results.get(0).author());
    }
}
