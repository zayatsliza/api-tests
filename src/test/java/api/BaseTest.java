package api;

import io.restassured.http.Headers;
import org.junit.jupiter.api.Test;
import services.PayloadBuilder;

import java.util.*;

import static io.restassured.RestAssured.given;

public class BaseTest {

    @Test
    void postEndpoint() {
//        ArrayList<Map<String, String>> songs = new ArrayList<>();
//        Map<String, String> song1 = new LinkedHashMap<>();
//        song1.put("name", "disco");
//        song1.put("duration", "11");
//        song1.put("genre", "country");
//        song1.put("language", "english");
//
//        Map<String, String> song2 = new LinkedHashMap<>();
//        song2.put("name", "disco2");
//        song2.put("duration", "112");
//        song2.put("genre", "country2");
//        song2.put("language", "english2");
//        songs.add(song1);
//        songs.add(song2);
//        int statusCode = new PayloadBuilder("https://httpbin.org/post")
//                .withId("1")
//                .withRecordName("jorjia")
//                .withLocation("package.yaml")
//                .withCountry("US")
//                .withRegions(new String[]{"portland", "sfo", "atlanta"})
//                .withSongs(songs)
//                .build();
//
//        System.out.println("The actual status id:" + statusCode);
//        assert statusCode == 200;
        String body = """
                {
                    "id": "test-access-1",
                    "record_name": "eminem",
                    "location": "package.yaml",
                    "songs": [
                        {
                                "gename": "disco",
                                "duration": 29900,
                                "genre": "country",
                                "language": "english",
                        },
                        {
                            "name": "theatre",
                            "duration": 43234,
                            "genre": "rock",
                            "language": "french",
                        }
                    ],
                    "country": "US",
                    "regions": ["portland","sfo","atlanta"]
                }

                """;
        given()
                .baseUri("https://httpbin.org")
                .body(body)
                .accept("application/json")
                .when()
                .post("/post")
                .then()
                .statusCode(200);
    }

    @Test
    void getEndpoint() {
        given()
                .baseUri("https://httpbin.org")
                .when()
                .get("/ip")
                .then()
                .statusCode(200);
    }

    @Test
    void putEndpoint() {
        given()
                .baseUri("https://httpbin.org")
                .body("{n:1234}")
                .when()
                .put("/put")
                .then()
                .statusCode(200);
    }

    @Test
    void deleteEndpoint() {
        given()
                .baseUri("https://httpbin.org")
                .when()
                .delete("/delete")
                .then()
                .statusCode(200);
    }

    @Test
    void addHeaders() {
        given()
                .header("X-Custom-Header", "foo").
                headers("X-Very-Custom-Header", "bar").
                baseUri("https://httpbin.org")
                .when()
                .get("/headers")
                .then()
                .statusCode(200);
    }
}
