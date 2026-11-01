package com.teja;

import java.sql.*;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = System.getenv("DB_USERNAME");
        String password = System.getenv("DB_PASSWORD");

        if (username == null || password == null) {
            System.out.println("Database credentials are missing!");
            return;
        }

        try (Connection con = DriverManager.getConnection(url, username, password);
             Statement stmt = con.createStatement()) {

            System.out.println("Database connected successfully!");

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS student (" +
                            "rollno INT PRIMARY KEY, " +
                            "name VARCHAR(50), " +
                            "age INT)"
            );

            // Batch processing
            try {
                stmt.addBatch("INSERT INTO student VALUES (104, 'suresh', 24)");
                stmt.addBatch("INSERT INTO student VALUES (105, 'priya', 23)");
                stmt.addBatch("INSERT INTO student VALUES (106, 'arun', 25)");

                int[] results = stmt.executeBatch();

                System.out.println("Commands processed: " + results.length);

                for (int count : results) {
                    System.out.println("Rows affected: " + count);
                }

            } catch (BatchUpdateException e) {
                System.out.println("Batch processing failed!");
                System.out.println("Successful update counts: "
                        + e.getUpdateCounts());
            }

            // Normal insert
            try {
                stmt.executeUpdate(
                        "INSERT INTO student (rollno, name, age) VALUES " +
                                "(101, 'teja', 22), " +
                                "(102, 'hari', 20), " +
                                "(103, 'rahul', 21)"
                );

                System.out.println("Students inserted successfully!");

            } catch (SQLIntegrityConstraintViolationException e) {
                System.out.println("Some student records already exist.");
            }

            // Retrieve records
            try (ResultSet rs = stmt.executeQuery("SELECT * FROM student")) {

                while (rs.next()) {
                    System.out.println(
                            rs.getInt("rollno") + " " +
                                    rs.getString("name") + " " +
                                    rs.getInt("age")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed!");
            e.printStackTrace();
        }
    }
}