package in.co.rays.proj04.bean;

import java.sql.ResultSet;
import java.util.Date;

public class StudentBean extends BaseBean {

	private String firstname;
	private String lastname;
	private Date dob;
	private String gender;
	private String mobileno;
	private String email;
	private Long collegeid;
	private String collegename;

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

	public void setResultset(ResultSet rs) {
		try {
			super.setResultset(rs);
			this.setFirstname(rs.getString("first_name"));
			this.setLastname(rs.getString("last_name"));
			this.setDob(rs.getDate("dob"));
			this.setGender(rs.getString("gender"));
			this.setMobileno(rs.getString("mobile_no"));
			this.setEmail(rs.getString("email"));
			this.setCollegeid(rs.getLong("college_id"));
			this.setCollegename(rs.getString("college_name"));

		} catch (Exception e) {
			e.printStackTrace();

		}
	}
}
