package com.studentmanagement;

import com.studentmanagement.db.DBConnection;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        DBConnection.getConnection();

    }
}
