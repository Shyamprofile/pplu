package Testngpractice;
import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.sql.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.beust.jcommander.internal.Lists;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;

import io.opentelemetry.sdk.logs.data.Body;
import io.restassured.http.Header;
import io.restassured.http.Headers;

import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import petstore.pojoclass;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

@Listeners(ListenerImplementation.class)
public class restassuredpractice {
	Logger logger =LogManager.getLogger(this.getClass());
	rutecreation rt =new rutecreation();
	Faker fk = new Faker();
	restassuredpracticepatch rs= new restassuredpracticepatch();
	restassuredpracticepatch ri= new restassuredpracticepatch();
	@BeforeTest
	public void createrandomdata() {
	
	System.out.println(rs);
	rs.setId(fk.hashCode());
	rs.setUsername(fk.name().username());
	rs.setFirstname(fk.name().firstName());
	rs.setLastname(fk.name().lastName());
	rs.setEmail(fk.internet().emailAddress());
	rs.setPassword(fk.internet().password());
	rs.setPhone(fk.phoneNumber().cellPhone());
	rs.setUserstatus(fk.hashCode());
	System.out.println(rs.getFirstname());
	System.out.println(rs.getLastname());

		ri.setId(rs.getId());
		ri.setUsername(rs.getUsername());
		ri.setFirstname(rs.getFirstname());
		ri.setLastname(fk.name().lastName());
		ri.setEmail(rs.getEmail());
		ri.setPassword(rs.getPassword());
		ri.setPhone(rs.getPhone());
		ri.setUserstatus(rs.getUserstatus());
		System.out.println(ri.getFirstname());
		System.out.println(ri.getLastname());
	}
	
	@Test(priority =1)
	public void createuseryu() {
		Response res = rt.createuser(rs);
		res.then().statusCode(200);
		logger.info("User created");
	}
//	@Test(priority =2)
//	public void putuser() {
//		Response res = rt.putuser(this.rs.getUsername(), this.rs.getPassword(),ri);
//		res.then().log().body();
//		logger.info("User updated");
//	}	

}
