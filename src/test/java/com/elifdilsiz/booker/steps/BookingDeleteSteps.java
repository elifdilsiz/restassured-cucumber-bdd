package com.elifdilsiz.booker.steps;

import com.elifdilsiz.booker.BaseSpec;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

public class BookingDeleteSteps extends BaseSpec {
    private final ScenarioContext ctx;
    public BookingDeleteSteps(ScenarioContext ctx) { this.ctx = ctx; }

    public BookingDeleteSteps delete() {
        ensureId(); ensureToken();

        given().spec(spec)
                .accept(ContentType.JSON)
                .cookie("token", ctx.token)
                .pathParam("id", ctx.bookingId)
                .when().delete("/booking/{id}")
                .then()
                .log().ifValidationFails()
                .statusCode(anyOf(is(201), is(200)));

        return this;
    }

    public BookingDeleteSteps assertDeletedIs404() {
        ensureId();

        given().spec(spec)
                .accept(ContentType.JSON)
                .pathParam("id", ctx.bookingId)
                .when().get("/booking/{id}")
                .then()
                .log().ifValidationFails()
                .statusCode(404);

        return this;
    }

    private void ensureId() {
        if (ctx.bookingId == null || ctx.bookingId <= 0)
            throw new IllegalStateException("bookingId yok (önce randevu oluşturunuz)");
    }

    private void ensureToken() {
        if (ctx.token == null || ctx.token.isBlank())
            throw new IllegalStateException("token yok (önce login olunuz)");
    }
}
