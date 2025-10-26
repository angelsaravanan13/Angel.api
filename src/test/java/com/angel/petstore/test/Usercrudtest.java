package com.angel.petstore.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.angel.petstore.model.User;

public class Usercrudtest extends Basetest {

    String username = "angel_user_123";

    @Test(priority = 1)
    public void createUser() {
        User user = new User(101, username, "Angel", "Saravanan",
                "angel@example.com", "pass123", "9876543210", 1);

        given()
            .contentType(ContentType.JSON)
            .body(user)
        .when()
            .post("/user")
        .then()
            .statusCode(200);  // check that user creation succeeded
    }

    @Test(priority = 2, dependsOnMethods = {"createUser"})
    public void getUser() {
        String response = given()
            .when()
            .get("/user/" + username)
            .then()
            .statusCode(200)
            .extract().asString();

        Assert.assertTrue(response.contains(username), "Response should contain username");
    }

    @Test(priority = 3, dependsOnMethods = {"getUser"})
    public void updateUser() {
        User updatedUser = new User(101, username, "AngelUpdated", "S",
                "angelupdated@example.com", "pass123", "9999999999", 1);

        given()
            .contentType(ContentType.JSON)
            .body(updatedUser)
        .when()
            .put("/user/" + username)
        .then()
            .statusCode(200);

        // Verify update
        String response = given()
            .when()
            .get("/user/" + username)
            .then()
            .statusCode(200)
            .extract().asString();

        Assert.assertTrue(response.contains("AngelUpdated"), "User should be updated");
    }

    @Test(priority = 4, dependsOnMethods = {"updateUser"})
    public void deleteUser() {
        given()
            .when()
            .delete("/user/" + username)
            .then()
            .statusCode(200);

        // Confirm deletion
        given()
            .when()
            .get("/user/" + username)
            .then()
            .statusCode(404);
    }
}