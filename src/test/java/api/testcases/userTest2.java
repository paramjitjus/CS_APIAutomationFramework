package api.testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.*;

import com.github.javafaker.Faker;

import api.endpoints.userEndPoints;
import api.endpoints.userEndPoints_withPropertiesfiles;
import api.payload.user;
import io.restassured.response.Response;

public class userTest2 {
	
	Faker faker;
	user userPayload = new user();
	userEndPoints_withPropertiesfiles userendpoints2;
	
	public static final Logger logger = LogManager.getLogger("APIAutomationFramework");
	
	@BeforeClass
	public void generateTestData() {
		faker = new Faker();
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		//logger
		
		
	}
	@Test(priority = 1)
	public void testNewUser() {
		Response response = userendpoints2.createUser(userPayload);
		//log responce
		System.out.println("add new user");
		response.then().log().all();
		
		//validation
		Assert.assertEquals(response.getStatusCode(),200);
		
		//log
		logger.info("User created");
	}
	@Test(priority = 2)
	public void testGetUser() {
		Response response = userendpoints2.getUser(this.userPayload.getUsername());
		//log responce
		System.out.println("get user");
		response.then().log().all();
		//validation
		Assert.assertEquals(response.getStatusCode(),200);
		//log
				logger.info("User fetched");
	
	}
	@Test(priority = 3)
	public void testUpdateUser() {
		userPayload.setFirstName(faker.name().firstName());
		Response response = userendpoints2.updateUser(this.userPayload.getUsername(),userPayload);
		//log responce

		response.then().log().all();
		//validation
		Assert.assertEquals(response.getStatusCode(),200);
		
		Response update = userendpoints2.getUser(this.userPayload.getUsername());
		update.then().log().all();
		//log
				logger.info("User updated");
	}
	@Test(priority = 4)
	public void testDeleteUser() {
		Response response = userendpoints2.deleteUser(this.userPayload.getUsername());
		//log responce
		response.then().log().all();
		System.out.println("deleted user");
		//validation
		Assert.assertEquals(response.getStatusCode(),200);
		//log
				logger.info("User deleted");
	}


}
