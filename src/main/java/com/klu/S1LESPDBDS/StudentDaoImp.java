package com.klu.S1LESPDBDS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.sql.DataSource;


public class StudentDaoImp  implements StudentDao{
          
  DataSource ds;
  public void setDs(DataSource ds) {
    this.ds=ds;
  }
  
  @Override
  public void insert(Student s) {
    // TODO Auto-generated method stub
    try {
    Connection conn = ds.getConnection();
    String query = "Insert into student values (?,?) ";
    PreparedStatement ps = conn.prepareStatement(query);
    ps.setInt(1, s.getSid());
    ps.setString(2,s.getSname());
    ps.executeUpdate();
    
          ps.close();
          conn.close();
    System.out.println("Inserted successfully ...");
    }
    catch(Exception e) {
      System.out.println(e.getMessage());
    }
    
  }

  @Override
  public void update(Student s) {
    // TODO Auto-generated method stub
    try {
    Connection conn = ds.getConnection();
    String query = "update student set sname=? where sid = ?";
    PreparedStatement ps = conn.prepareStatement(query);
    ps.setString(1,s.getSname() );
    ps.setInt(2, s.getSid());
    ps.executeUpdate();
     
          ps.close();
          conn.close();
    System.out.println("Updated successfully...");
    }
    catch(Exception e) {
      System.out.println(e.getMessage());
      
    }
    
  }

  @Override
  public void retrieve(int id) {
    // TODO Auto-generated method stub
    try {
      Connection conn = ds.getConnection();
      String query = "select * from student where sid = ?";
      PreparedStatement ps = conn.prepareStatement(query);
      
      ps.setInt(1, id);
              ResultSet rs = ps.executeQuery();
              while(rs.next()) {
                int sid = rs.getInt("sid");
                String sname = rs.getString("sname");
                System.out.println(sid + "  " +sname);
                
              }
              rs.close();
              ps.close();
              conn.close();
      
    }
    catch(Exception e) {
      System.out.println(e.getMessage());
    }
    
  }

  @Override
  public void delete(int id) {
    // TODO Auto-generated method stub
try {
  Connection conn = ds.getConnection();
  String query = "delete from student  where sid = ?";
  PreparedStatement ps = conn.prepareStatement(query);
  
  ps.setInt(1, id);
  ps.executeUpdate();
  System.out.println("deleted successfully ...");
  
     ps.close();
     conn.close();
    }
    catch(Exception e) {
      System.out.println(e.getMessage());
    }
    
  }

}
