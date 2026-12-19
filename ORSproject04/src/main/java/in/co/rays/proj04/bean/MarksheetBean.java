package in.co.rays.proj04.bean;

import java.sql.ResultSet;

public class MarksheetBean extends BaseBean {

	private String rollno;
	private Long studentid;
	private String name;
	private int physics;
	private int chemistry;
	private int maths;

	public String getRollno() {
		return rollno;
	}

	public void setRollno(String rollno) {
		this.rollno = rollno;
	}

	public Long getStudentid() {
		return studentid;
	}

	public void setStudentid(Long studentid) {
		this.studentid = studentid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPhysics() {
		return physics;
	}

	public void setPhysics(int physics) {
		this.physics = physics;
	}

	public int getChemistry() {
		return chemistry;
	}

	public void setChemistry(int chemistry) {
		this.chemistry = chemistry;
	}

	public int getMaths() {
		return maths;
	}

	public void setMaths(int maths) {
		this.maths = maths;
	}

	public void setReslutset(ResultSet rs) {
		try {
			super.setResultset(rs);
			this.setRollno(rs.getString("roll_no"));
			this.setStudentid(rs.getLong("student_id"));
			this.setName(rs.getString("name"));
			this.setPhysics(rs.getInt("physics"));
			this.setChemistry(rs.getInt("chemistry"));
			this.setMaths(rs.getInt("maths"));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
