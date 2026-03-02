package dbStepdefinitions;

import io.cucumber.java.en.Given;
import utilities.ConfigReader;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StepDefinitions {
    Connection connection;
    Statement statement;
    ResultSet resultSet;

    @Given("user connects to HMC database")
    public void user_connects_to_hmc_database() throws SQLException {
        String url = ConfigReader.getProperty("db.url");
        String username = ConfigReader.getProperty("db.username");
        String password = ConfigReader.getProperty("db.password");
        connection = DriverManager.getConnection(url, username, password);
        statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
    }

    @Given("user retrieves {string} data from {string} table")
    public void user_retrieves_data_from_table(String field, String table) throws SQLException {
        String readQuery = "SELECT " + field + " FROM " + table;
        resultSet = statement.executeQuery(readQuery);
    }

    @Given("user reads data in {string} column")
    public void user_reads_data_in_column(String field) throws SQLException {
        resultSet.first();
        System.out.println(resultSet.getString(field));
        resultSet.next();
        System.out.println(resultSet.getString(field));

        while (resultSet.next()) {
            System.out.println(resultSet.getString(field));
            resultSet.next();
        }

        resultSet.absolute(0);
        List<Double> priceList = new ArrayList<>();
        while (resultSet.next()) {
            priceList.add(resultSet.getDouble(field));
            resultSet.next();
        }
        System.out.println("PriceListSize: " + priceList.size());
        System.out.println(priceList);
    }
}
