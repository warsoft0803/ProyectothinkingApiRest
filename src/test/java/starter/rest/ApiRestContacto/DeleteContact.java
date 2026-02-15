package starter.rest.ApiRestContacto;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.annotations.CastMember;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Delete;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

@ExtendWith(SerenityJUnit5Extension.class)
class DeleteContact {

    @CastMember(name = "Brayam")
    Actor brayam;

    private static final String REST_API_URL =
            "https://thinking-tester-contact-list.herokuapp.com";

    //  Token válido
    private static final String TOKEN =
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTkyMWY2NzI0NTBhMzAwMTU3MzUwZjMiLCJpYXQiOjE3NzExODUwOTd9.HhOwQdI1ICRl5ymi4JJy2AfrTPIeutJuxBe_VDRvUnQ";

    // ContactId exacto
    private static final String CONTACT_ID =
            "699223eba0ed5b00154aaec8";

    @Test
    void deleteContact() {

        brayam.whoCan(CallAnApi.at(REST_API_URL));

        brayam.attemptsTo(
                Delete.from("/contacts/" + CONTACT_ID)
                        .with((RequestSpecification request) ->
                                request
                                        .header("Authorization", "Bearer " + TOKEN)
                                        .contentType(ContentType.JSON)
                        )
        );

        // Evidencia técnica
        System.out.println("Status code: "
                + SerenityRest.lastResponse().statusCode());

        System.out.println("Response body: "
                + SerenityRest.lastResponse().body().asString());

        // Validación del comportamiento REAL del backend
        SerenityRest.lastResponse()
                .then()
                .statusCode(anyOf(is(200), is(404)));
    }
}

