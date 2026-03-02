package dbStepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import utilities.DBUtils;

import java.sql.SQLException;

public class DBUtillStepDefinitions {

    @Given("user connects to HMC database using DBUtil")
    public void user_connects_to_hmc_database_using_dbutil() {
        DBUtils.getConnection();
    }
    @Given("user retrieves {string} data from {string} table using DBUtil")
    public void user_retrieves_data_from_table_using_dbutil(String field, String table) {
        // SELECT field FROM table;
        String readQuery="SELECT "+field+" FROM " + table;
        DBUtils.executeQuery(readQuery);

    }
    @Given("user reads data in {string} column using DBUtil")
    public void user_reads_data_in_column_using_dbutil(String field) throws SQLException {

        DBUtils.getResultset().first();

    }
    @Given("prints all {string} values with row number using DBUtil")
    public void prints_all_values_with_row_number_using_dbutil(String field) throws Exception {

        int rowCount=DBUtils.getRowCount();
        DBUtils.getResultset().first();
        int rowNumber=1;

        for (int i=1 ; i<rowCount ; i++){
            System.out.println(rowNumber + ".ci satirdaki "+field+": " + DBUtils.getResultset().getString(field));
            DBUtils.getResultset().next();
            rowNumber++;
        }

    }
    @Then("verifies that the {int}. {string} is {int} using DBUtil")
    public void verifies_that_the_value_is_expected_using_dbutil(Integer rowNumber, String field, Integer expectedPrice) throws SQLException {

        DBUtils.getResultset().absolute(rowNumber);
        double actualPrice=DBUtils.getResultset().getDouble(field);
        Assert.assertTrue(actualPrice==expectedPrice);

    }


    @Then("updates the Email of the record with IDHotel value {int} to {string} in tHOTEL table")
    public void updates_the_email_of_the_record_with_idhotel_value_to_in_thotel_table(int IDHotel, String newEmail) {

        // UPDATE Email FROM tHOTEL WHERE IDHotel='1016';
        String updateQuery="UPDATE tHOTEL  SET Email='"+newEmail+"'  WHERE IDHotel='"+IDHotel+"';";
        DBUtils.executeQuery(updateQuery);

    }
}
