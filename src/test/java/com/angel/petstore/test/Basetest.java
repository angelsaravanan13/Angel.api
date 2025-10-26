
package com.angel.petstore.test;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class Basetest {
    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }
}