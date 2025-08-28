package bdd;

import com.elifdilsiz.booker.steps.*;
import org.junit.jupiter.api.Assertions;
import io.cucumber.java.en.*;

public class BookingScenarioTests {
    private final ScenarioContext ctx = new ScenarioContext();

    @Given("I am authenticated as {string} with password {string}")
    public void auth(String user, String pass) {
        new AuthenticationSteps(ctx).login(user, pass);
        Assertions.assertNotNull(ctx.token, "Token alınamadı");
    }

    @Given("I create a booking for {string} {string} price {int} deposit {word} dates {string} {string} needs {string}")
    public void create(String first, String last, Integer price, String deposit, String in, String out, String needs) {
        new BookingCreateSteps(ctx).create(first, last, price, Boolean.parseBoolean(deposit), in, out, needs);
    }

    @When("I update the booking to firstname {string} lastname {string} price {int} deposit {word} dates {string} {string} needs {string}")
    public void update(String first, String last, Integer price, String deposit, String in, String out, String needs) {
        new BookingUpdateSteps(ctx).update(first, last, price, Boolean.parseBoolean(deposit), in, out, needs);
    }

    @Then("I delete the booking and it should be gone")
    public void deleteAndVerify() {
        new BookingDeleteSteps(ctx).delete().assertDeletedIs404();
    }
}
