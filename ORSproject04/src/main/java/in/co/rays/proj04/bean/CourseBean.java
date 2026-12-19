package in.co.rays.proj04.bean;

import java.sql.ResultSet;
import java.util.Date;

public class CourseBean extends BaseBean {
	private String name;
	private String duration;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}
public void setResultset(ResultSet rs) {
	try {
		super.setResultset(rs);
		this.setName(rs.getString("Name"));
		this.setDuration(rs.getString("duration"));
		
	}catch(Exception e) {
		e.printStackTrace();
	}
}
}
