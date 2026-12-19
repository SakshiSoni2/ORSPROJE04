package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.StudentBean;
import in.co.rays.proj04.model.StudentModel;

public class TestStudent {
public static void main (String[]args) throws ParseException{
	//add();
	//delete();
	//update();
	list();
}
public static void add() throws ParseException {
	StudentBean bean= new StudentBean ();
	StudentModel model =new StudentModel ();
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	bean.setId(2);
	bean.setFirstname("gita");
	bean.setLastname("sharma");
	bean.setDob((sdf.parse("2022-02-07")));
	bean.setGender("female");
	bean.setMobileno("76543245678");
	bean.setEmail("gita@gmail.com");
	bean.setCollegeid(876543456789L);
	bean.setCollegename("the visit international");
	bean.setCreatedBy("gita");
	bean.setModifiedBy("gita");
	bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
	bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
	model.add(bean);
	System.out.println("succescfullyyyy");
}
public static void delete() {
	StudentBean bean = new StudentBean ();
	StudentModel model = new StudentModel();
	model.delete(1);
	System.out.println("deleteted dateee");
}
public static void update() throws ParseException {
	StudentBean bean = new StudentBean ();
	StudentModel model = new StudentModel ();
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	bean.setId(1);
	bean.setFirstname("gita");
	bean.setLastname("sharma");
	bean.setDob((sdf.parse("2022-02-07")));
	bean.setGender("male");
	bean.setMobileno("76543245678");
	bean.setEmail("dsa@gmail.com");
	bean.setCollegeid(876543456789L);
	bean.setCollegename("BB20");
	bean.setCreatedBy("gita");
	bean.setModifiedBy("gita");
	model.update(bean);
	System.out.println ("update sececcfulyyyy");
}
public static void list() {
	StudentBean bean =new StudentBean ();
	StudentModel model =new StudentModel();
	List<StudentBean>list=model.list();
	for(StudentBean user:list) {
		System.out.println(user.getId());
		System.out.println (user.getFirstname());
		System.out.println (user.getLastname());
		System.out.println (user.getDob());
		System.out.println (user.getGender());
		System.out.println (user.getEmail());
		System.out.println (user.getCollegeid());
		System.out.println (user.getMobileno());
System.out.println (user.getCollegename());
System.out.println(user.getCreatedBy());
System.out.println (user.getModifiedBy());
System.out.println (user.getCreatedDatetime());
System.out.println (user.getModifiedDatetime());

		
	}
}
}
