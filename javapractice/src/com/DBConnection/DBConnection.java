package com.DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/original", "root",
				"Pradeepchandu@#123");

		Statement st = con.createStatement();

//		String sql = "select * from emp";
//		ResultSet rs = st.executeQuery(sql);
		
		String sql="update emp set sal='10000' where empno='7369'";
        int rs = st.executeUpdate(sql);


        String select = "SELECT * FROM emp WHERE empno = 7369";
        ResultSet rs1 = st.executeQuery(select);

        // 3. Print updated employee details
        while (rs1.next()) {

            System.out.println("Employee Number: " + rs1.getInt(1));
            System.out.println("Employee Name: " + rs1.getString(2));
            System.out.println("Job: " + rs1.getString(3));
            System.out.println("Manager: " + rs1.getInt(4));
            System.out.println("Hire Date: " + rs1.getDate(5));
            System.out.println("Salary: " + rs1.getInt(6));
            System.out.println("Commission: " + rs1.getInt(7));
            System.out.println("Department Number: " + rs1.getInt(8));

        }
		
		rs1.close();
		st.close();
		con.close();
	}

}
