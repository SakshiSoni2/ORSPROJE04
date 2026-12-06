package in.co.rays.proj04.bean;

import java.util.Date;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserBean extends BaseBean {

	private String firstname;
	private String lastname;
	private String login;
	private String password;
	private Date dob;
	private String mobileNo;
	private long roleId;
	private String gender;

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

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = (Date) dob;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public long getRoleId() {
		return roleId;
	}

	public void setRoleId(long roleId) {
		this.roleId = roleId;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	@Override
	public void setResultset(ResultSet rs) {
		try {
			super.setResultset(rs);
			this.setFirstname(rs.getString("First_name"));
			this.setLastname(rs.getString("Last_name"));
			this.setLogin(rs.getString("login"));
			this.setPassword(rs.getString("password"));
			this.setDob(rs.getDate("dob"));
			this.setMobileNo(rs.getString("mobile_no"));
			this.setRoleId(rs.getLong("role_Id"));
			this.setGender(rs.getString("gender"));

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}