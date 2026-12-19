package in.co.rays.proj04.bean;

import java.sql.ResultSet;
import java.util.Date;

public class FacultyBean extends BaseBean {
	private String firstname;
	private String lastname;
	private Date dob;
	private String gender;
	private String mobileno;
	private String email;
	private Long collegeid;
	private String collegename;
	private Long courseid;
	private String coursename;
	private Long subjectid;
	private String subjectname;

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getMobileno() {
		return mobileno;
	}

	public void setMobileno(String mobileno) {
		this.mobileno = mobileno;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getCollegeid() {
		return collegeid;
	}

	public void setCollegeid(Long collegeid) {
		this.collegeid = collegeid;
	}

	public String getCollegename() {
		return collegename;
	}

	public void setCollegename(String collegename) {
		this.collegename = collegename;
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

	public Long getSubjectid() {
		return subjectid;
	}

	public void setSubjectid(Long subjectid) {
		this.subjectid = subjectid;
	}

	public String getSubjectname() {
		return subjectname;
	}

	public void setSubjectname(String subjectname) {
		this.subjectname = subjectname;
	}

	public void setResultset(ResultSet rs) {
		try {
			super.setResultset(rs);
			this.setFirstname(rs.getString("first_name"));
			this.setLastname(rs.getString("last_name"));
			this.setDob(rs.getDate("dob"));
			this.setGender(rs.getString("gender"));
			this.setEmail(rs.getString("email"));
			this.setCollegeid(rs.getLong("college_id"));
			this.setCollegename(rs.getString("college_name"));
			this.setCourseid(rs.getLong("course_id"));
			this.setCoursename(rs.getString("course_name"));
			this.setSubjectid(rs.getLong("subject_id"));
			this.setSubjectname(rs.getString("subject_name"));

		} catch (Exception e) {
			e.printStackTrace();

		}
	}
}
