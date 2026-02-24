package steps;

import database.DatabaseManager;
import io.cucumber.java.en.*;
import java.sql.*;

import static org.junit.Assert.*;

public class TankSteps {
    private ResultSet resultSet;

    @Given("the tank database is initialized")
    public void initializeDatabase() throws SQLException {
        DatabaseManager.createTable();
    }

    @When("I add a tank with name {string}, ammunition {string}, and country {string}")
    public void addTank(String name, String ammunition, String country) throws SQLException {
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO tank (name, ammunition, country) VALUES (?, ?, ?)")) {

            stmt.setString(1, name);
            stmt.setString(2, ammunition);
            stmt.setString(3, country);
            stmt.executeUpdate();
        }
    }

    @Then("the tank {string} should exist in the database")
    public void verifyTankExists(String name) throws SQLException {
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "SELECT COUNT(*) FROM tank WHERE name = ?")) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            rs.next();

            int count = rs.getInt(1);
            assertTrue(count > 0);
        }
    }
    @When("I search for the tank {string}")
    public void searchTank(String name) throws SQLException {
        Connection conn = DatabaseManager.getConnection();
        PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM tank WHERE name = ?");
        stmt.setString(1, name);
        resultSet = stmt.executeQuery();
    }
    @Then("the ammunition should be {string}")
    public void verifyAmmunition(String expectedAmmo) throws SQLException {
        if (resultSet.next()) {
            String ammo = resultSet.getString("ammunition");
            assertEquals(expectedAmmo, ammo);
        } else {
            fail("Tank not found");
        }
    }
    @When("I update the ammunition of {string} to {string}")
    public void updateAmmunition(String name, String newAmmo) throws SQLException {
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "UPDATE tank SET ammunition = ? WHERE name = ?")) {

            stmt.setString(1, newAmmo);
            stmt.setString(2, name);
            stmt.executeUpdate();
        }
    }
    @Then("the ammunition of {string} should be {string}")
    public void verifyUpdatedAmmo(String name, String expectedAmmo) throws SQLException {
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "SELECT ammunition FROM tank WHERE name = ?")) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                assertEquals(expectedAmmo, rs.getString("ammunition"));
            } else {
                fail("Tank not found");
            }
        }
    }
    @When("I delete the tank {string}")
    public void deleteTank(String name) throws SQLException {
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "DELETE FROM tank WHERE name = ?")) {

            stmt.setString(1, name);
            stmt.executeUpdate();
        }
    }
    @Then("the tank {string} should not exist in the database")
    public void verifyTankNotExists(String name) throws SQLException {
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "SELECT COUNT(*) FROM tank WHERE name = ?")) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            rs.next();

            int count = rs.getInt(1);
            assertEquals(0, count);
        }
    }

}