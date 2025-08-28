package com.elifdilsiz.booker.steps;

import com.elifdilsiz.booker.BaseSpec;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class BookingCreateSteps extends BaseSpec {
    private final ScenarioContext ctx;
    public BookingCreateSteps(ScenarioContext ctx) { this.ctx = ctx; }

    public BookingCreateSteps create(String firstname, String lastname, int totalprice, boolean depositpaid,
                                     String checkin, String checkout, String needs) {

        Map<String,Object> dates = new HashMap<>();
        dates.put("checkin", checkin);
        dates.put("checkout", checkout);

        Map<String,Object> booking = new HashMap<>();
        booking.put("firstname", firstname);
        booking.put("lastname", lastname);
        booking.put("totalprice", totalprice);
        booking.put("depositpaid", depositpaid);
        booking.put("bookingdates", dates);
        if (needs != null && !needs.isBlank()) booking.put("additionalneeds", needs);

        ctx.bookingId = given().spec(spec)
                .header("Accept", "application/json")
                .cookie("token", ctx.token)
                .body(booking)
                .when().post("/booking")
                .then().statusCode(200)
                .body("bookingid", notNullValue())
                .extract().path("bookingid");
        return this;
    }
}
