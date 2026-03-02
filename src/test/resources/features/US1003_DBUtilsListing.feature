
Feature: US1003 Listing with table name and field

  Scenario: TC03 User should be able to list with table name and field

    Given user connects to HMC database using DBUtil
    And user retrieves "Email" data from "tHOTEL" table using DBUtil
    And prints all "Email" values with row number using DBUtil
