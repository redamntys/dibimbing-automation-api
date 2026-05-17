package tests.booker;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class createBooking extends BaseTest {
    //ambil base url
    BaseTest baseUrl = new BaseTest();
    Response response;

    @BeforeMethod
    public void setUp(){
        RestAssured.baseURI = baseUrl.getBookerBaseUrl();
    }

    //membuat payload create booking (JSON)
    public JSONObject bookingPayload() {
        JSONObject bookingdates = new JSONObject();
        bookingdates.put("checkin", "2026-05-17");
        bookingdates.put("checkout", "2026-05-19");

        JSONObject data = new JSONObject();
        data.put("firstname","Bunga");
        data.put("lastname","Anggrek");
        data.put("totalprice","250000");
        data.put("depositpaid",true);
        data.put("bookingdates",bookingdates);
        data.put("additionalneeds","Breakfast");

    return data;

    }
    //create booking API (hit api URL)
    @Test
    public void createBooking(){
        JSONObject payload = bookingPayload();
        Response response = given()
                .header("Content-Type","application/json")
                .body(payload.toJSONString())
                .when()
                .post("booking")
                .then()
                .statusCode(200)//assertion
                .extract().response();

        System.out.println("==== Create Booking =====");
        System.out.println("Status Code: "+ response.getStatusCode());
        System.out.println("Response Body: " + response.asPrettyString());

        //assertion
        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals(jsonPath.getString("booking.firstname"),"Bunga");
        Assert.assertEquals(jsonPath.getString("booking.lastname"),"Anggrek");
        Assert.assertEquals(jsonPath.getInt("booking.totalprice"),250000);
        Assert.assertEquals(jsonPath.getBoolean("booking.depositpaid"),true);
        Assert.assertEquals(jsonPath.getString("booking.bookingdates.checkin"),"2026-05-17");
        Assert.assertEquals(jsonPath.getString("booking.bookingdates.checkout"),"2026-05-19");
        Assert.assertEquals(jsonPath.getString("booking.additionalneeds"),"Breakfast");
    }

}
