package com.campus.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.campus.model.Course;
import com.campus.util.DBUtil;

public class CourseDAO {
	public void addCourse(Course course) {
		try {
			Connection conn = DBUtil.getConnection();
			
			String sql = "insert into course (course_name, course_code, credits) values (?, ?, ?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setString(1,  course.getCourseName());
			ps.setString(2,  course.getCourseCode());
			ps.setInt(3,  course.getCredits());
			
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public List<Course> getAllCourses() {
		List<Course> list = new ArrayList<>();
		
		try {
			Connection conn = DBUtil.getConnection();
			
			String sql = "select * from course";
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				Course course = new Course();
				course.setId(rs.getInt("id"));
				course.setCourseName(rs.getString("course_name"));
				course.setCourseCode(rs.getString("course_code"));
				course.setCredits(rs.getInt("credits"));
				
				list.add(course);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	// DELETE
	public void deleteCourse(int id) {

	    try {
	        Connection conn = DBUtil.getConnection();

	        String sql = "DELETE FROM course WHERE id=?";
	        PreparedStatement ps = conn.prepareStatement(sql);

	        ps.setInt(1, id);

	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	// GET COURSE BY ID (for update)
	public Course getCourseById(int id) {

	    Course course = null;

	    try {
	        Connection conn = DBUtil.getConnection();

	        String sql = "SELECT * FROM course WHERE id=?";
	        PreparedStatement ps = conn.prepareStatement(sql);

	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            course = new Course();
	            course.setId(rs.getInt("id"));
	            course.setCourseName(rs.getString("course_name"));
	            course.setCourseCode(rs.getString("course_code"));
	            course.setCredits(rs.getInt("credits"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return course;
	}

	// UPDATE
	public void updateCourse(Course course) {

	    try {
	        Connection conn = DBUtil.getConnection();

	        String sql = "UPDATE course SET course_name=?, course_code=?, credits=? WHERE id=?";
	        PreparedStatement ps = conn.prepareStatement(sql);

	        ps.setString(1, course.getCourseName());
	        ps.setString(2, course.getCourseCode());
	        ps.setInt(3, course.getCredits());
	        ps.setInt(4, course.getId());

	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}
