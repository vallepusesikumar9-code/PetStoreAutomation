package api.test;

import java.util.logging.LogManager;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;

public class userTests {

	Faker faker;
	User userPayload;
	public Logger logger;
	@BeforeClass
	public void setup() {

		faker = new Faker();
		userPayload = new User();

		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirtsName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password());
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		
//		logger=LogManager.getLogger(this.getClass());
		
		

	}

	@Test(priority = 1)
	public void testPostUser() {
		


		Response response = UserEndPoints.createUser(userPayload);

		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		

	}

	@Test(priority = 2)
	public void testGetUserByName() {
		


		Response response = UserEndPoints.readUser(this.userPayload.getUsername());

		response.then().log().all();

		//Assert.assertEquals(response.getStatusCode(), 200);

	}

	@Test(priority = 3)
	public void testUpdateUserByName() {
//		update data using payload
		
//		logger.info("************** Updating User********");
		userPayload.setFirtsName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());

		Response response = UserEndPoints.updateUser(this.userPayload.getUsername(), userPayload);

		response.then().log().body().statusCode(200);

		Assert.assertEquals(response.getStatusCode(), 200);
		
//		logger.info("************** Updated User********");
		
//		 checking data afetr update
		Response responseAfterUpdate = UserEndPoints.readUser(this.userPayload.getUsername());

		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 4)
	public void testDeleteUserByName() {

		
//		logger.info("************** Deleting User********");
		Response response = UserEndPoints.deleteUser(this.userPayload.getUsername());

		response.then().log().all();
//
//		Assert.assertEquals(response.getStatusCode(), 200);
//		
//		logger.info("************** Deleted User********");
		



	}

}
