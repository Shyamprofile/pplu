package Testngpractice;

import java.util.ResourceBundle;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class rutecreation {
	public ResourceBundle geturls(){
		ResourceBundle rr= ResourceBundle.getBundle("practiceurl") ;
		return rr;
	}
	public  Response createuser(restassuredpracticepatch userpayload) {
		Response res=given().contentType("application/json").body(userpayload)
		.when().post(geturls().getString("createuser"));
		return res;	
	}
	public  Response putuser(String username,String password ,restassuredpracticepatch userpayload) {
		System.out.println(username +"iiii"+ password);
		Response res=given().auth().basic(username, password)
				.pathParam("username", username)
				.contentType("application/json").body(userpayload)
		.when().post(geturls().getString("getuser"));
		return res;	
	}

}
