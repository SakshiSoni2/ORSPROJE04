package in.co.rays.proj04.bean;

import java.sql.ResultSet;
import java.util.Date;

public class TimeTableBean extends BaseBean {
	private String semester;
	private String descripation;
	private Date examdate;
	private String examtime;
	private Long courseid;
	private String coursename;
	private Long subjectid;
	private String subjectname;

	public String getSemester() {
		return semester;
	}

	public void setSemester(String semester) {
		this.semester = semester;
	}

	public String getDescripation() {
		return descripation;
	}

	public void setDescripation(String descripation) {
		this.descripation = descripation;
	}

	public Date getExamdate() {
		return examdate;
	}

	public void setExamdate(Date examdate) {
		this.examdate = examdate;
	}

	public String getExamtime() {
		return examtime;
	}

	public void setExamtime(String examtime) {
		this.examtime = examtime;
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
			this.setSemester(rs.getString("Semester"));
			this.setDescripation(rs.getString("Descripation"));
			this.setExamdate(rs.getDate("Examdate"));
			this.setExamtime(rs.getString("Examtime"));
			this.setCourseid(rs.getLong("CourseId"));
			this.setCoursename(rs.getString("CourseName"));
			this.setSubjectid(rs.getLong("SubjectId"));
			this.setSubjectname(rs.getNString("SubjectName"));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
