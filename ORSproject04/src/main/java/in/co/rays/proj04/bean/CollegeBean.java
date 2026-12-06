package in.co.rays.proj04.bean;

import java.sql.ResultSet;

public class CollegeBean extends BaseBean  {
public String name;
public String address;
public String State;
public String city;
public String phoneno;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public String getState() {
	return State;
}
public void setState(String state) {
	State = state;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public String getPhoneno() {
	return phoneno;
}
public void setPhoneno(String phoneno) {
	this.phoneno = phoneno;
}
@Override 
public void setResultset(ResultSet rs) {
	try {
		super.setResultset(rs);
		this.setName(rs.getString("Name"));
		this.setAddress(rs.getString("Address"));
		this.setState(rs.getString("State"));
		this.setCity(rs.getString("City"));
		this.setPhoneno(rs.getString("Phoneno"));
	}catch(Exception e) {
	e.printStackTrace();
	}
	
}

}
