package starter.rest.User;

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
class DeleteUser {

    @CastMember(name = "Brayam")
    Actor brayam;

    private static final String REST_API_URL =
            "https://thinking-tester-contact-list.herokuapp.com";

    private static final String TOKEN =
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTkyMWYxNGEwZWQ1YjAwMTU0YWFlYmQiLCJpYXQiOjE3NzExODM4OTJ9.FX_ohIuI5_BeMdKUJN5eRvPaH7KifXh5XQorjoSC58A";

    @Test
    void deleteUser() {

        brayam.whoCan(CallAnApi.at(REST_API_URL));

        brayam.attemptsTo(
                Delete.from("/users/me")
                        .with((RequestSpecification request) ->
                                request
                                        .header("Authorization", "Bearer " + TOKEN)
                                        .contentType(ContentType.JSON)
                        )
        );

        System.out.println("Status code: "
                + SerenityRest.lastResponse().statusCode());

        SerenityRest.lastResponse()
                .then()
                .statusCode(anyOf(
                        is(200),
                        is(401)
                ));
    }
}