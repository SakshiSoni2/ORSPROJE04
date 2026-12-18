package in.co.rays.proj04.bean;

import java.sql.ResultSet;

public class SubjectBean extends BaseBean {
	private String name;
	private Long courceid;
	private String coursename;
	private String descripation;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getCourceid() {
		return courceid;
	}

	public void setCourceid(Long courceid) {
		this.courceid = courceid;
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
			this.setName(rs.getString("Name"));
			this.setCourceid(rs.getLong("CourseId"));
			this.setCoursename(rs.getString("CourseName"));
			this.setDescripation(rs.getString("Descripation"));

		} catch (Exception e) {
			e.printStackTrace();

		}
	}
}
