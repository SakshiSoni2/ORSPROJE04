package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.SubjectBean;
import in.co.rays.proj04.model.SubjectModel;

public class TestSubject {
public static void main(String[]args) {
	//add();
	//update();
	//delete();
	list();
}
public static void add() {
	SubjectBean bean = new SubjectBean ();
	SubjectModel model =  new SubjectModel();
	bean.setId(1);
	bean.setName("raam");
	bean.setCourseid(2l);
	bean.setCoursename("maths");
	bean.setDescripation("karma");
	bean.setCreatedBy("raam");
	bean.setModifiedBy("raam");
	bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
	bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
	model.add(bean);
	System.out.println ("add successfully");
	
}
public static void  update () {
	SubjectBean bean = new SubjectBean ();
	SubjectModel model =  new SubjectModel();
	bean.setId(1);
	bean.setName("raam");
	bean.setCourseid(2l);
	bean.setCoursename("maths");
	bean.setDescripation("karma");
	bean.setCreatedBy("raam");
	bean.setModifiedBy("raam");
	bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
	bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
	model.update(bean);
	System.out.println ("update successfully");
}
public static void delete () {
	SubjectBean bean = new SubjectBean ();
	SubjectModel model =  new SubjectModel();
	model.delete(1);
	System.out.println ("delete succeccfully");
	
}
public static void list() {
	SubjectBean bean = new SubjectBean ();
	SubjectModel model =  new SubjectModel();
	List<SubjectBean>list=model.list();
	for(SubjectBean user :list) {
		System.out.println (user.getId());
		System.out.println (user.getName());
		System.out.println (user.getCourseid());
		System.out.println (user.getCoursename());
		System.out.println (user.getDescripation());
		System.out.println (user.getCreatedBy());
		System.out.println (user.getModifiedBy());
		System.out.println (user.getCreatedDatetime());
		System.out.println (user.getModifiedDatetime());
		
		
		
	}
}
}
