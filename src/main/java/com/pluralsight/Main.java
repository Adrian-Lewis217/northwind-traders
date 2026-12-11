package com.pluralsight;

import com.pluralsight.data.SupplierDao;
import com.pluralsight.models.Supplier;
import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final String URL = "jdbc:mysql://localhost:3306/northwind";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "yearup26";

    public static void main(String[] args) {
        DataSource dataSource = createDataSource();

        Scanner scanner = new Scanner(System.in);

        SupplierDao supplierDao = new SupplierDao(dataSource);

        System.out.println("Enter the Id of the supplier.");
        int supplierId = scanner.nextInt();
        scanner.nextLine();

        List<Supplier> found = supplierDao.getById(supplierId);

        for (Supplier supplier : found) {
            System.out.println(supplier.getSupplierID() + " ," +
                    supplier.getCompanyName() + " ," +
                    supplier.getContactName() + " ," +
                    supplier.getCountry());
        }


    }

    private static DataSource createDataSource() {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl(URL);
        dataSource.setUsername(USERNAME);
        dataSource.setPassword(PASSWORD);
        return dataSource;
    }
}
