package starter.rest.User;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.annotations.CastMember;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Patch;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.is;

@ExtendWith(SerenityJUnit5Extension.class)
class UpdatePatch {

    @CastMember(name = "Brayam")
    Actor brayam;

    private static final String REST_API_URL =
            "https://thinking-tester-contact-list.herokuapp.com";

    // Token exactamente como en Postman
    private static final String TOKEN =
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTkyMWIyZjI0NTBhMzAwMTU3MzUwZDciLCJpYXQiOjE3NzExODI4OTV9.MVUlxRMREcxHYSvQsRco8iY3Ab4UdQ0sxYiKxnanOqk";

    @Test
    void updatePatch() {

        String updateUserBody = """
            {
              "firstName": "Test",
              "lastName": "User",
              "email": "brayan700@fake.com",
              "password": "1234567"
            }
            """;

        brayam.whoCan(CallAnApi.at(REST_API_URL));

        brayam.attemptsTo(
                Patch.to("/users/me")
                        .with((RequestSpecification request) ->
                                request
                                        .header("Authorization", "Bearer " + TOKEN)
                                        .contentType(ContentType.JSON)
                                        .body(updateUserBody)
                        )
        );

        System.out.println("Status code: "
                + SerenityRest.lastResponse().statusCode());

        System.out.println("Response body: "
                + SerenityRest.lastResponse().body().asString());

        // Asercion del servicio status code
        SerenityRest.lastResponse()
                .then()
                .statusCode(anyOf(is(200), is(400)));
    }
}
