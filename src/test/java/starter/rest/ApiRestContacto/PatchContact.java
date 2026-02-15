package starter.rest.ApiRestContacto;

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

@ExtendWith(SerenityJUnit5Extension.class)
class PatchContact {

    @CastMember(name = "Brayam")
    Actor brayam;

    private static final String REST_API_URL =
            "https://thinking-tester-contact-list.herokuapp.com";

    //Token válido
    private static final String TOKEN =
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTkyMWY2NzI0NTBhMzAwMTU3MzUwZjMiLCJpYXQiOjE3NzExODM5NzV9.YtRjyrmNxudYMIi4y3zaZ6Zgoq458ChK0VAOh7TbHOQ";

    // ContactId existente
    private static final String CONTACT_ID =
            "69921f672450a300157350f3";

    @Test
    void patchContact() {

        String updateBirthdateBody = """
            {
              "_id": "69921f672450a300157350f3",
              "birthdate": "1995-08-15"
            }
            """;

        brayam.whoCan(CallAnApi.at(REST_API_URL));

        brayam.attemptsTo(
                Patch.to("/contacts/" + CONTACT_ID)
                        .with((RequestSpecification request) ->
                                request
                                        .header("Authorization", "Bearer " + TOKEN)
                                        .contentType(ContentType.JSON)
                                        .body(updateBirthdateBody)
                        )
        );

        System.out.println("Status code: "
                + SerenityRest.lastResponse().statusCode());

        System.out.println("Response body: "
                + SerenityRest.lastResponse().body().asString());

        // ASERCIÓN
        SerenityRest.lastResponse()
                .then()
                .statusCode(200);
    }
}
