import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

abstract public class BaseTest {

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = "http://13.222.228.78:8080";

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
