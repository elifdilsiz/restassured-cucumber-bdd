package com.elifdilsiz.booker.steps;

import com.elifdilsiz.booker.BaseSpec;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthenticationSteps extends BaseSpec {
    private final ScenarioContext ctx;
    public AuthenticationSteps(ScenarioContext ctx) { this.ctx = ctx; }

    public AuthenticationSteps login(String username, String password) {
        String json = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", username, password);

        ctx.token = given().spec(spec)
                .body(json)
                .when().post("/auth")
                .then().statusCode(200)
                .body("token", not(isEmptyOrNullString()))
                .extract().path("token");
        return this;
    }
}
