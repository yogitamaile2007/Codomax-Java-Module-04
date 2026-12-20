
package com.codomax.studentmanagement;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("JDBC Connection Test Successful!");

            try {
                con.close();
                System.out.println("Connection closed successfully!");
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            System.out.println("JDBC Connection Test Failed!");
        }
    }
}
