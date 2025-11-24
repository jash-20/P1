package apiScripts;

import org.testng.annotations.Test;

import generic.SpecBuilder;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Create_User {
	
	@Test
	public void create() 
	{
	SpecBuilder sp = new SpecBuilder();
	
	 RequestSpecification req = sp.req("{\r\n"
			+ "    \"name\": \"morpheus\",\r\n"
			+ "    \"job\": \"leader\"\r\n"
			+ "}","application/json");
	 
	 ResponseSpecification res = sp.res(201,"job","leader","HTTP/1.1 201 Created",9000l);
	
	
	RestAssured.given().headers("x-api-key","reqres-free-v1").spec(req).when().post("https://reqres.in/api/users").then().spec(res).log().all();
	}
}
