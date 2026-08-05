import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

import static io.restassured.RestAssured.*;

public class CRUDOperation {

    public static String recordId;

    @Test(priority = 1)
    public void createRecord() {
        JSONObject data = new JSONObject();
        data.put("Name", "ajay");
        data.put("id", "2");
        data.put("school", "yamunanagar");
        data.put("Section", "B");

        JSONObject body = new JSONObject();
        body.put("data", data);

        Response rs = RestAssured.given()
                .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                .header("X-Reqres-Env", "prod")
                .header("Content-Type", "application/json")
                .body(body.toString())
                .baseUri("https://reqres.in")
                .when().post("/api/collections/users/records?project_id=32402");
        rs.then().statusCode(201).log().all();
        JsonPath js = rs.jsonPath();
        recordId = js.getString("data.id");
        System.out.println(recordId);
    }

    @Test(priority = 2)
    public void updateRecord() {
        JSONObject data = new JSONObject();
        data.put("Name", "amit");
        data.put("id", "2");
        data.put("school", "st johns");
        data.put("Section", "B");

        JSONObject body = new JSONObject();
        body.put("data", data);
        System.out.println(recordId);
        Response rs = RestAssured.given()
                .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                .header("X-Reqres-Env", "prod")
                .header("Content-Type", "application/json")
                .body(body.toString())
                .baseUri("https://reqres.in")
                .when().put("/api/collections/users/records/" + recordId + "?project_id=32402");
        rs.then().statusCode(200).log().all();
    }


    @Test(priority = 3, enabled = true)
    public void listAllRecord() {
        Response rs = RestAssured.given()
                .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                .header("X-Reqres-Env", "prod")
                .baseUri("https://reqres.in")
                .when().get("/api/collections/users/records?project_id=32402");
        rs.then().statusCode(200).log().all();
    }

    @Test(priority = 4)
    public void deleteRecords() {
        Response rs = RestAssured.given()
                .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                .header("X-Reqres-Env", "prod")
                .baseUri("https://reqres.in")
                .when()
                .delete("/api/collections/users/records/" + recordId + "?project_id=32402");
        rs.then().statusCode(204).log().all();
    }

    @Test(priority = 5, enabled = true)
    public void listAllRecord1() {
        listAllRecord();
    }

    @Test(priority = 6, enabled = false)
    public void deleteAllRecord() {
        Response rs = RestAssured
                .given()
                .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                .header("X-Reqres-Env", "prod")
                .baseUri("https://reqres.in")
                .get("/api/collections/users/records?project_id=32402");
        List<String> allrecord = rs.jsonPath().getList("data.id");
        System.out.println(allrecord.toString());

        for (String s1 : allrecord) {
            Response rs1 = RestAssured
                    .given()
                    .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                    .header("X-Reqres-Env", "prod").
                    when().delete("https://reqres.in/api/collections/users/records/" + s1 + "?project_id=32402");
            System.out.println("Deleted sucess " + s1);
            rs1.then().statusCode(204).log().all();

        }
    }

    @Test(priority = 7, enabled = false)
    public void validateStatusMessage() {
        RequestSpecification rs = RestAssured.given()
                .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                .header("X-Reqres-Env", "prod");

        rs.baseUri("https://reqres.in/api/collections/users/records/09834bbb-3054-4baf-bff1-967de9059c85?project_id=32402");

        Response response = rs.get();
        ValidatableResponse vr = response.then();
        vr.statusCode(200).statusLine("HTTP/1.1 200 OK");

        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode, 200);

        String statusline = response.getStatusLine();
        SoftAssert softAssert = new SoftAssert();
        Assert.assertEquals(statusline, "HTTP/1.1 200 OK");

    }

    @Test(priority = 8, enabled = true)
    public void validateHeaders() {
        RequestSpecification rs = RestAssured.given()
                .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                .header("X-Reqres-Env", "prod");

        rs.baseUri("https://reqres.in");
        rs.basePath("/api/collections/users/records/09834bbb-3054-4baf-bff1-967de9059c85?project_id=32402");
        Response response = rs.get();
        String responsetype = response.header("Content-Type");
        String responsetype1 = response.header("Transfer-Encoding");
        System.out.print(responsetype);
        System.out.print(responsetype1);
        Headers headerlist = response.getHeaders();
        for (Header headers : headerlist) {
            System.out.println("Header key is " + headers.getName() + "Header value is " + headers.getValue());
        }

        Assert.assertTrue(responsetype.contains("application/json"));

    }

    @Test(priority = 9)
    public void validateResponseJsonBody() {
        RequestSpecification rs = RestAssured.given()
                .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                .header("X-Reqres-Env", "prod");
        rs.baseUri("https://reqres.in");
        rs.basePath("/api/collections/users/records/09834bbb-3054-4baf-bff1-967de9059c85?project_id=32402");
        Response response = rs.get();

        ResponseBody responseBody = response.getBody();
        String rsbosdy = responseBody.asString();
        System.out.print(rsbosdy);
        Assert.assertEquals(rsbosdy.contains("Anchal"), true, "Assertion failed");


    }

    @Test(priority = 10)
    public void validateResponseBodywithRespectToNodeValueUsingJsonPath() {
        RequestSpecification rs = RestAssured.given()
                .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                .header("X-Reqres-Env", "prod");
        rs.baseUri("https://reqres.in");
        rs.basePath("/api/collections/users/records?project_id=32402");

        Response response = rs.get();
        JsonPath jsonPath = response.jsonPath();
        String Name = jsonPath.get("data[1].data.Name");
        Assert.assertEquals(Name, "ajay");
    }

    @Test(priority = 11)
    public void queryParameterTestsForTwoPage(){
        RequestSpecification rs = RestAssured.given()
                .header("x-api-key", "pro_6b90065a0a903a4b2d3ab557a03c15da12a83a7bb53a06190a792e5995a326fb")
                .header("X-Reqres-Env", "prod");

        rs.baseUri("https://reqres.in");
        rs.basePath("/api/users");
       rs.queryParam("page", 2);

        Response response = rs.get();
        JsonPath js = response.jsonPath();
        String name = js.get("data[1].first_name");
        Assert.assertEquals(name, "Lindsay");
        System.out.println(response.getBody().asString());
    }
}