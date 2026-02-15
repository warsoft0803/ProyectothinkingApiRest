package starter.rest.ApiRestContacto;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.annotations.CastMember;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Put;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(SerenityJUnit5Extension.class)
class PutContact {

    @CastMember(name = "Brayam")
    Actor brayam;

    private static final String REST_API_URL =
            "https://thinking-tester-contact-list.herokuapp.com";

    private static final String TOKEN =
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTkxNGJhNjI3NThmZDAwMTU5OTNlNTQiLCJpYXQiOjE3NzExMjk3NjZ9.hlF0-gxFLNe2lujaBEkb0oaG1bTlKEbQx6w1tkY-VLM";

    // id de contacto existente para realizar la prueba de actualización
    private static final String CONTACT_ID = "699211a52450a300157350bf";

    @Test
    void validacionput() {

        String updateContactBody = "    {\n" +
                "        \"firstName\": \"Prueba5\",\n" +
                "        \"lastName\": \"pruebas\",\n" +
                "        \"birthdate\": \"2021-02-32\",\n" +
                "        \"email\": \"pruebas@pruebas.com\",\n" +
                "        \"phone\": \"23422342354\",\n" +
                "        \"street1\": \"calle 3\",\n" +
                "        \"street2\": \"clla3\",\n" +
                "        \"city\": \"bogotas\",\n" +
                "        \"stateProvince\": \"libres1\",\n" +
                "        \"postalCode\": \"110321\",\n" +
                "        \"country\": \"colombia\"\n" +
                "    }";

        brayam.whoCan(CallAnApi.at(REST_API_URL));

        brayam.attemptsTo(
                Put.to("/contacts/" + CONTACT_ID)
                        .with((RequestSpecification request) ->
                                request
                                        .header("Authorization", "Bearer " + TOKEN)
                                        .contentType(ContentType.JSON)
                                        .body(updateContactBody)
                        )
        );

        // Evidencia code y respuesta
        System.out.println("Status code: "
                + SerenityRest.lastResponse().statusCode());

        System.out.println("Response body: "
                + SerenityRest.lastResponse().body().asString());

        // Asercion del servicio status code
        SerenityRest.lastResponse()
                .then()
                .statusCode(400);
    }
}

