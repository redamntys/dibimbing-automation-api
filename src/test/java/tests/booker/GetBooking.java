package tests.booker;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetBooking extends BaseTest {
    //ambil base url
    BaseTest baseTest= new BaseTest();
    Response response;

    @BeforeMethod
    public void setUp(){
        RestAssured.baseURI = baseTest.getBookerBaseUrl();
    }

    //lakukan get booking all

    @Test
    public void getBooking() {
        Response response = given()
                .when()
                .get("Booking")
                .then()
                .extract().response();

        System.out.println("==== Get/Booking =====");
        System.out.println("Status Code: "+ response.getStatusCode());
        System.out.println("Response Body: " + response.asPrettyString());
        //tambahkan assertion/verification
    }
    @Test
    public void getBookingIds(){
        Response response = given()
                .when()
                .get("booking/1")
                .then()
                .statusCode(200)//assertion
                .contentType(ContentType.JSON)
                .extract().response();

        System.out.println("==== Get/Booking by ID =====");
        System.out.println("Status Code: "+ response.getStatusCode());
        System.out.println("Response Body: " + response.asPrettyString());

        //assert firstname, assert lastname, assert total price
        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals(jsonPath.getString("firstname"),"James");
        Assert.assertEquals(jsonPath.getString("lastname"),"Brown");
        Assert.assertEquals(jsonPath.getInt("totalprice"),111);
    }
    //lakukan get booking by id
    //verify assertion get booking ID 1
}
