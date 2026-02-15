package starter.rest.User;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.annotations.CastMember;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Post;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

@ExtendWith(SerenityJUnit5Extension.class)
class CreateUser {

    @CastMember(name = "Brayam")
    Actor brayam;

    private static final String REST_API_URL =
            "https://thinking-tester-contact-list.herokuapp.com";

    @Test
    void createUser() {

        String createUser = "{\n" +
                "    \"firstName\": \"Test\",\n" +
                "    \"lastName\": \"User\",\n" +
                "    \"email\": \"brayan1100@fake.com\",\n" +
                "    \"password\": \"123456789\"\n" +
                "}";

        brayam.whoCan(CallAnApi.at(REST_API_URL));

        brayam.attemptsTo(
                Post.to("/users")
                        .with((RequestSpecification request) ->
                                request
                                        .contentType(ContentType.JSON)
                                        .body(createUser)
                        )
        );

        // Imprimir respuesta y status code
        System.out.println("Response body: "
                + SerenityRest.lastResponse().body().asString());

        System.out.println("Status code: "
                + SerenityRest.lastResponse().statusCode());

        // Asercion del servicio status code
        SerenityRest.lastResponse()
                .then()
                .statusCode(anyOf(is(201), is(400)));
    }
}
