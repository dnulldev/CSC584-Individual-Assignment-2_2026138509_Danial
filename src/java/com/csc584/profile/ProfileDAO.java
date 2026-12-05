package com.csc584.profile;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfileDAO {

    private static final String URL = "jdbc:derby://localhost:1527/StudentProfilesDB";
    private static final String USER = "app";
    private static final String PASSWORD = "app";

    
    private Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.apache.derby.jdbc.ClientDriver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    
    private ProfileBean mapRow(ResultSet rs) throws SQLException {
        return new ProfileBean(
                rs.getString("studentID"),
                rs.getString("name"),
                rs.getString("programme"),
                rs.getString("email"),
                rs.getString("hobbies"),
                rs.getString("introduction"));
    }

   
    public void insert(ProfileBean p) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getStudentID());
            ps.setString(2, p.getName());
            ps.setString(3, p.getProgramme());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntroduction());
            ps.executeUpdate();
        }
    }

 
    public List<ProfileBean> getAll() throws SQLException, ClassNotFoundException {
        List<ProfileBean> list = new ArrayList<>();
        String sql = "SELECT * FROM Profile ORDER BY name";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    
    public ProfileBean getById(String studentID) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM Profile WHERE studentID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    
    public List<ProfileBean> search(String keyword) throws SQLException, ClassNotFoundException {
        List<ProfileBean> list = new ArrayList<>();
        String sql = "SELECT * FROM Profile "
                + "WHERE UPPER(studentID) LIKE ? OR UPPER(name) LIKE ? ORDER BY name";
        String like = "%" + keyword.toUpperCase() + "%";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, like);
            ps.setString(2, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

   
    public void update(ProfileBean p) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE Profile SET name = ?, programme = ?, email = ?, "
                + "hobbies = ?, introduction = ? WHERE studentID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getProgramme());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getHobbies());
            ps.setString(5, p.getIntroduction());
            ps.setString(6, p.getStudentID());
            ps.executeUpdate();
        }
    }

    
    public void delete(String studentID) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM Profile WHERE studentID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentID);
            ps.executeUpdate();
        }
    }
}