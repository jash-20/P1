package apiScripts;

import org.testng.annotations.Test;

import generic.SpecBuilder;
import io.restassured.RestAssured;
import io.restassured.specification.ResponseSpecification;

public class Get_User_Details {
	
	@Test
	public void get()
	{
	SpecBuilder sp = new SpecBuilder();
	
	 ResponseSpecification res = sp.res(200,"data[1].first_name","Lindsay","HTTP/1.1 200 OK",9000l);
	 
	 
	 RestAssured.given().headers("x-api-key","reqres-free-v1").contentType("application/json").when().get("https://reqres.in/api/users?page=2").then().spec(res).log().all();
	
	}
}
