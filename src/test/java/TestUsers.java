import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dto.UserRq;
import dto.UserRs;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;

public class TestUsers extends BaseTest {

    @Test
    @DisplayName("CreateUser")
    void createUser() {
        UUID userId = UUID.randomUUID();
        String email = userId + "@gmail.com";

        UserRq user = new UserRq();
        user.setName("Ivan Petrov");
        user.setAge(18);
        user.setEmail(email);

        ObjectMapper mapper = new ObjectMapper();
        String json;
        try {
            json = mapper.writeValueAsString(user);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }


//        UserRs rs = given()
//                .when()
//                .body(json)
//                .post("/api/users")
//                .then()
//                .statusCode(201)
//                .extract()
//                .as(UserRs.class);

        try {
            UserRq urq = mapper.readValue(json, UserRq.class);
            System.out.println(urq.getName());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }


//        assert (rs.getUser_id() != null);
//        assert (rs.getName().equals("Ivan Petrov"));
//        assert (rs.getEmail().equals(email));
//        assert (rs.getAge() == 18);
//        assert (rs.getBalance() != null);
    }
}
