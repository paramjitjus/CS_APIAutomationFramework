package api.testcases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.userEndPoints;
import api.payload.user;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class UserTestDD {
	user userPayload = new user();

	@Test(priority = 1,dataProvider = "AllData", dataProviderClass = DataProviders.class)
	public void testNewUser(String UserId, String username,String fname,String lname, String email, String password,String phone) {

		userPayload.setId(Integer.parseInt(UserId));
		userPayload.setUsername(username);
		userPayload.setFirstName(fname);
		userPayload.setLastName(lname);
		userPayload.setEmail(email);
		userPayload.setPassword(password);
		userPayload.setPhone(phone);
		
		Response response = userEndPoints.createUser(userPayload);
		//log responce
		System.out.println("add new user");
		response.then().log().all();
		
		//validation
		AssertJUnit.assertEquals(response.getStatusCode(),200);
	}
	
	@Test(priority = 2,dataProvider="userNameData", dataProviderClass = DataProviders.class)
	public void testGetUser(String username) {
		Response response = userEndPoints.getUser(username);
		//log responce
		System.out.println("get user");
		response.then().log().all();
		//validation
		AssertJUnit.assertEquals(response.getStatusCode(),200);
		
	
	}
	
	@Test(priority = 3, dataProvider="userNameData", dataProviderClass = DataProviders.class)
	public void testDeleteUser(String username) {
		Response response = userEndPoints.deleteUser(username);
		//log responce
		response.then().log().all();
		System.out.println("deleted user");
		//validation
		AssertJUnit.assertEquals(response.getStatusCode(),200);
	}
}
