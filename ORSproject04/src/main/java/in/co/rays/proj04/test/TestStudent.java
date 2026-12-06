package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import in.co.rays.proj04.bean.StudentBean;
import in.co.rays.proj04.model.StudentModel;

public class TestStudent {
public static void main (String[]args) throws ParseException{
	add();
	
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
}
