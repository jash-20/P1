package generic;

import org.hamcrest.Matchers;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilder {
	
	
	public RequestSpecification req(String body,String content)
	{
	RequestSpecBuilder req = new RequestSpecBuilder();
	 RequestSpecification reqq = req.setBody(body).setContentType(content).build();
	 return reqq;	
	}
	
	public ResponseSpecification res(int code,String key,String value,String sline,long time)
	{
		ResponseSpecBuilder res = new ResponseSpecBuilder();
		ResponseSpecification ress = res.expectStatusCode(code).expectBody(key,Matchers.equalTo(value)).expectStatusLine(sline).expectResponseTime(Matchers.lessThan(time)).build();
	    return ress;
	}
}
