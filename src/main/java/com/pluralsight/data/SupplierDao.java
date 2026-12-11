package com.pluralsight.data;

import com.pluralsight.models.Supplier;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierDao {
    private final DataSource dataSource;

    public SupplierDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Supplier> getById(int supplierId){
        List<Supplier> suppliers = new ArrayList<>();

        // SQL Query
        String sql = "Select SupplierID, CompanyName, ContactName,Country From suppliers WHERE SupplierID = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)){

            // Set the value of ?
            statement.setInt(1,supplierId);

            try (ResultSet result = statement.executeQuery()){
                while(result.next()) {
                    suppliers.add(new Supplier(result.getInt(supplierId),
                            result.getString("CompanyName"),
                            result.getString("ContactName"),
                            result.getString("Country")));
                }

            }
        } catch (SQLException e) {
            System.out.println("getById failed: " + e.getMessage());
        }

        return suppliers;
    }
}
