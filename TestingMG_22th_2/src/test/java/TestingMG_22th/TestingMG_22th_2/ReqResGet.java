package TestingMG_22th.TestingMG_22th_2;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ReqResGet {
	public static void main(String args[]) throws InterruptedException {
		
		RestAssured.baseURI = "https://reqres.in";
		
 
		
		String EndP = "/api/users";
		String apiKey = "reqres-free-v1";		
		Response response = RestAssured
					.given().relaxedHTTPSValidation()
					.auth().oauth2(apiKey)
					.when()
					.get(EndP)
					.then()
					.extract()
					.response();
		int scode = response.getStatusCode();
		System.out.println("The Status Code is  : " + scode);
		String statusLine =response.statusLine();
		int statusCode1=response.getStatusCode();
		String statusLine1 = response.getStatusLine();
		
		String bodyData = response.getBody().asPrettyString();
		System.out.println(bodyData);
	}
}
