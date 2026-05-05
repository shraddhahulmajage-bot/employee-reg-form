package net.javaguides.registration.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import net.javaguides.registration.module.Employee;

public class EmployeeDao {

    public int registerEmployee(Employee employee) {
    	System.out.println("DAO METHOD CALLED");

        int result = 0;

        String INSERT_USERS_SQL =
        "INSERT INTO employee(first_name,last_name,username,password,address,contact) VALUES(?,?,?,?,?,?)";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/emp",
                    "root",
                    "#SHradha806");

            PreparedStatement preparedStatement =
                    connection.prepareStatement(INSERT_USERS_SQL);

            preparedStatement.setString(1, employee.getFirstName());
            preparedStatement.setString(2, employee.getLastName());
            preparedStatement.setString(3, employee.getUsername());
            preparedStatement.setString(4, employee.getPassword());
            preparedStatement.setString(5, employee.getAddress());
            preparedStatement.setString(6, employee.getContact());

            System.out.println(preparedStatement);

            result = preparedStatement.executeUpdate();

            System.out.println("Data Inserted Successfully");
            System.out.println(result);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
}