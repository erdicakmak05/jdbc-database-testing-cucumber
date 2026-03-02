
Feature: US1001 User can connect to database and perform read operations
  @not
  Scenario: TC01 User should be able to connect to database and read desired data

    Given user connects to HMC database
    And user retrieves "Price" data from "tHOTELROOM" table
    # SELECT Price FROM tHOTELROOM
    And user reads data in "Price" column
