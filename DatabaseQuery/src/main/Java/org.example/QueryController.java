package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;

import java.sql.*;

public class QueryController {
    // Database connections (Driver,URL ,User,Password)
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://cis3270db.mysql.database.azure.com:3306/Test";
    private static final String USER = "dbooker8";
    private static final String PASSWORD = "Deandre12$";

    // getConnection() Method
    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }


    // These must match the fx:id you set in Scene Builder exactly
    @FXML
    private TextField queryField;

    @FXML
    private TextArea resultsArea;

    @FXML
    private Button executeButton;

    @FXML
    public void initialize() {
        System.out.println("Controller loaded and UI components injected!");
    }

    // Execute button logic
    @FXML
    public void handleExecuteButton(ActionEvent event) {
        // Clear the old results
        resultsArea.clear();
        // get the text
        String query = queryField.getText().trim();
        // Check if empty
        if (query.isEmpty()) {
            resultsArea.setText("Error: Query cannot be empty. ");
            return;
        }
        // 4. Get the first word to check query type
        String firstWord = query.split("\\s+")[0].toUpperCase();

        // 5. Validate the query type
        if (!firstWord.equals("SELECT") && !firstWord.equals("UPDATE") && !firstWord.equals("DELETE")) {
            resultsArea.setText("Error: Only SELECT, UPDATE, and DELETE queries are allowed.");
            return;
        }
        // 6. Execute the query
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {

            if (firstWord.equals("SELECT")) {
                ResultSet rs = stmt.executeQuery(query);
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();
                StringBuilder builder = new StringBuilder();

                // Add column headers
                for (int i = 1; i <= columnCount; i++) {
                    builder.append(metaData.getColumnName(i)).append("\t");
                }
                builder.append("\n");

                // Add row data
                while (rs.next()) {
                    for (int i = 1; i <= columnCount; i++) {
                        builder.append(rs.getString(i)).append("\t");
                    }
                    builder.append("\n");
                }

                // Display the results
                resultsArea.setText(builder.toString());

            } else {
                // UPDATE or DELETE
                int rowsAffected = stmt.executeUpdate(query);
                resultsArea.setText("Success! Rows affected: " + rowsAffected);
            }

        } catch (SQLException e) {
            resultsArea.setText("SQL Error: " + e.getMessage());
        }
    }
}