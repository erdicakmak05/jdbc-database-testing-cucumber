Feature: US1004 User updates records

  Scenario: TC04 User should be able to update the Email of a record with given IDHotel value

    Given user connects to HMC database using DBUtil
    Then updates the Email of the record with IDHotel value 1016 to "sizoldunuz@gmail.com" in tHOTEL table
