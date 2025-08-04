package api.endpoints;
import static io.restassured.RestAssured.given;

import api.payload.user;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class userEndPoints {
	
	//create  request methods - use routes urls
	public static Response createUser(user payload) {
		Response response = given()
				.accept(ContentType.JSON)
				.contentType(ContentType.JSON)
				.body(payload)
				.when().post(Routes.postURL);
				return response;
	}
	public static Response getUser(String username) {
		Response response = given()
				.accept(ContentType.JSON)
				.pathParam("username", username)
				.when().get(Routes.getURL);
				return response;
	}
	public static Response updateUser(String username, user payload) {
		Response response = given()
				.accept(ContentType.JSON)
				.contentType(ContentType.JSON)
				.pathParam("username", username)
				.body(payload)
				.when().put(Routes.putURL);
				return response;
	}
	public static Response deleteUser(String username) {
		Response response = given()
				.accept(ContentType.JSON)
				.pathParam("username", username)
				.when().delete(Routes.deleteURL);
				return response;
	}
	
}
