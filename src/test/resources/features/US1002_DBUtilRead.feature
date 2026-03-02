Feature: US1002 User connects to database using DBUtil and reads desired field information


  Scenario: TC02 User should be able to query with table and field name


    Given user connects to HMC database using DBUtil
    And user retrieves "Price" data from "tHOTELROOM" table using DBUtil
    And user reads data in "Price" column using DBUtil
    And prints all "Price" values with row number using DBUtil
    Then verifies that the 4. "Price" is 425 using DBUtil
