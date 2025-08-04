package api.endpoints;
import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payload.user;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class userEndPoints_withPropertiesfiles {
	
	static ResourceBundle getURL() 
	{
		ResourceBundle routes = ResourceBundle.getBundle("routes"); //load properties files
		return routes;
		
	}
	
	//create  request methods - use routes urls
	public static Response createUser(user payload) {
		String postURL = getURL().getString("postURL");
		Response response = given()
				.accept(ContentType.JSON)
				.contentType(ContentType.JSON)
				.body(payload)
				.when().post(postURL);
				return response;
	}
	public static Response getUser(String username) {
		String getURL = getURL().getString("getURL");

		Response response = given()
				.accept(ContentType.JSON)
				.pathParam("username", username)
				.when().get(getURL);
				return response;
	}
	public static Response updateUser(String username, user payload) {
		String putURL = getURL().getString("putURL");

		Response response = given()
				.accept(ContentType.JSON)
				.contentType(ContentType.JSON)
				.pathParam("username", username)
				.body(payload)
				.when().put(putURL);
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
