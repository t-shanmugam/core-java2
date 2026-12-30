package com.student;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
public class UpdateTable {
	public static void main(String[] args) {
		String sql="UPDATE students SET course=? WHERE id =?";
		
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setString(1,"Spring Boot");
			ps.setInt(2,2);
			
			int result=ps.executeUpdate();
			
			if(result>0) {
				System.out.println("Student Updated Successfully!");
			}else {
				System.out.println("Student Not Found!");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
