package api.testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import api.endPoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class UserTestDataDriven {
	
	User userPayload;
	public static Logger logger;
	
	@Test(priority=1, dataProvider="AllData", dataProviderClass=DataProviders.class)
	public void testCreateUser(String userId, String UserName, String fname, String lname, String email, String pwd, String phone){
        
		userPayload = new User();
		
		userPayload.setId(Integer.parseInt(userId));
		userPayload.setUsername(UserName);
		userPayload.setFirstName(fname);
		userPayload.setLastName(lname);
		userPayload.setEmail(email);
		userPayload.setPassword(pwd);
		userPayload.setPhone(phone);
		
		//logger = LogManager.getLogger("RestAssuredAutomationFramework_test");
		logger = LogManager.getLogger(UserTestDataDriven.class);
		
		Response response = UserEndPoints.createUser(userPayload);
		
		System.out.println("Create User.");
		//log response
		response.then().log().all();
		//validation
		Assert.assertEquals(response.getStatusCode(), 200);
		//log
		logger.info("Create User executed.");
	}
	
	@Test(priority=2, dataProvider="userNameData", dataProviderClass=DataProviders.class)
	public void testGetUserData(String username) {
		Response response = UserEndPoints.getUser(username);
		
		//log response
		response.then().log().all();
		//validation
		Assert.assertEquals(response.getStatusCode(), 200);
		//log
		logger.info("Get User Data executed.");
	}
	
	@Test(priority=3, dataProvider="userNameData", dataProviderClass=DataProviders.class)
	public void testDeleteUser(String username) {
		
		Response response = UserEndPoints.deleteUser(username);
		System.out.println("Delete User Data.");
		//log response
		response.then().log().all();
		//validation
		Assert.assertEquals(response.getStatusCode(), 200);
		//log
		logger.info("Delete User executed.");
	}	
}
