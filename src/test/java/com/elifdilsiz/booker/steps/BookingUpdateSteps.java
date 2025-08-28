package com.elifdilsiz.booker.steps;

import com.elifdilsiz.booker.BaseSpec;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class BookingUpdateSteps extends BaseSpec {
    private final ScenarioContext ctx;
    public BookingUpdateSteps(ScenarioContext ctx) { this.ctx = ctx; }

    public BookingUpdateSteps update(String firstname, String lastname, int totalprice, boolean depositpaid,
                                     String checkin, String checkout, String needs) {
        ensureId(); ensureToken();

        Map<String,Object> dates = new HashMap<>();
        dates.put("checkin", checkin);
        dates.put("checkout", checkout);

        Map<String,Object> payload = new HashMap<>();
        payload.put("firstname", firstname);
        payload.put("lastname", lastname);
        payload.put("totalprice", totalprice);
        payload.put("depositpaid", depositpaid);
        payload.put("bookingdates", dates);
        if (needs != null && !needs.isBlank()) payload.put("additionalneeds", needs);

        given().spec(spec)
                .header("Accept", "application/json")
                .cookie("token", ctx.token)
                .pathParam("id", ctx.bookingId)
                .body(payload)
                .when().put("/booking/{id}")
                .then().statusCode(200)
                .body("firstname", equalTo(firstname))
                .body("lastname", equalTo(lastname))
                .body("totalprice", equalTo(totalprice));
        return this;
    }

    private void ensureId(){ if (ctx.bookingId == null || ctx.bookingId <= 0) throw new IllegalStateException("bookingId yok önce randevu oluştur"); }
    private void ensureToken(){ if (ctx.token == null || ctx.token.isBlank()) throw new IllegalStateException("token yok önce login ol"); }
}
