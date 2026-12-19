package in.co.rays.proj04.bean;

import java.sql.ResultSet;

public class SubjectBean extends BaseBean {
	private String name;
	private Long courseid;
	private String coursename;
	private String descripation;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	

	public Long getCourseid() {
		return courseid;
	}

	public void setCourseid(Long courseid) {
		this.courseid = courseid;
	}

	public String getCoursename() {
		return coursename;
	}

	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}

	public String getDescripation() {
		return descripation;
	}

	public void setDescripation(String descripation) {
		this.descripation = descripation;
	}

	public void setRusltset(ResultSet rs) {
		
		try {
			super.setResultset(rs);
			this.setName(rs.getString("name"));
			this.setCourseid(rs.getLong("course_id"));
			this.setCoursename(rs.getString("course_name"));
			this.setDescripation(rs.getString("descripation"));

		} catch (Exception e) {
			e.printStackTrace();

		}
	}
}
