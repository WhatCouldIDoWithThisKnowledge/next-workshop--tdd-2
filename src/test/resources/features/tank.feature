Feature: Tank database

  Scenario: Add a tank to the database
    Given the tank database is initialized
    When I add a tank with name "Leopard 2", ammunition "120mm", and country "Germany"
    Then the tank "Leopard 2" should exist in the database

  Scenario: Retrieve tank ammunition
    Given the tank database is initialized
    And I add a tank with name "Abrams", ammunition "120mm", and country "USA"
    When I search for the tank "Abrams"
    Then the ammunition should be "120mm"

  Scenario: Update tank ammunition
    Given the tank database is initialized
    And I add a tank with name "T-90", ammunition "125mm", and country "Russia"
    When I update the ammunition of "T-90" to "130mm"
    Then the ammunition of "T-90" should be "130mm"

  Scenario: Delete a tank
    Given the tank database is initialized
    And I add a tank with name "Challenger 2", ammunition "120mm", and country "UK"
    When I delete the tank "Challenger 2"
    Then the tank "Challenger 2" should not exist in the database