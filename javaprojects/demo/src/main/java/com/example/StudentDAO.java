package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentDAO {

    @PostMapping
    public String addStudent(@RequestBody Map<String, Object> body) {
        String name = (String) body.get("name");
        int age = Integer.parseInt(body.get("age").toString());
        String course = (String) body.get("course");

        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO student(name, age, course) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.executeUpdate();
            return "Student Added Successfully!";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    @GetMapping
    public List<Map<String, Object>> getAllStudents() {
        List<Map<String, Object>> students = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM student";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> s = new HashMap<>();
                s.put("id", rs.getInt("id"));
                s.put("name", rs.getString("name"));
                s.put("age", rs.getInt("age"));
                s.put("course", rs.getString("course"));
                students.add(s);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return students;
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Map<String, Object> body) {
        String name = (String) body.get("name");
        int age = Integer.parseInt(body.get("age").toString());
        String course = (String) body.get("course");

        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE student SET name=?, age=?, course=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.setInt(4, id);
            ps.executeUpdate();
            return "Student Updated Successfully!";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM student WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return "Student Deleted Successfully!";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}