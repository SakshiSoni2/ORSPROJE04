package in.co.rays.proj04.test;

import java.util.Date;
import java.util.List;
import java.sql.Timestamp;

import in.co.rays.proj04.bean.MarksheetBean;
import in.co.rays.proj04.model.MarksheetModel;

public class TestMarksheet {
public static void main (String[]args ) {
	//add();
	//delete();
	list();
	//update();
	
	
}
public static void add() {
	MarksheetBean bean = new MarksheetBean ();
	MarksheetModel model = new MarksheetModel ();
	bean.setRollno("23456543");
	bean.setStudentid(3l);
	bean.setName("siddhi");
	bean.setPhysics(345);
	bean.setChemistry(422);
	bean.setMaths(122);   
	bean.setCreatedBy("siddhi");
	bean.setModifiedBy("siddhi");
	bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
	bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
	model.add(bean);
	System.out.println ("succecfulyyy addddd");
	
}
public static void update() {
	MarksheetBean bean = new MarksheetBean ();
	MarksheetModel model = new MarksheetModel ();
	bean.setId(1);
	bean.setRollno("23456543");
	bean.setStudentid(3l);
	bean.setName("khushi");
	bean.setPhysics(345);
	bean.setChemistry(422);
	bean.setMaths(122);
	bean.setCreatedBy("khuu");
	bean.setModifiedBy("khuuu");
	
	model.update(bean);
	System.out.println ("update seccessfulyyyyy");
	

}
public static void delete() {
	MarksheetBean bean = new  MarksheetBean ();
	MarksheetModel model = new MarksheetModel();
	model.delete(1);
	System.out.println ("delete seccefulllyyyy");
}

public static void list(){
	MarksheetBean bean = new MarksheetBean ();
	MarksheetModel model = new MarksheetModel ();
	List<MarksheetBean>list=model.list();
	for(MarksheetBean user:list) {
		System.out.println (user.getId());
		System.out.println (user.getRollno());
		System.out.println (user.getName());
		System.out.println (user.getStudentid());
		System.out.println (user.getPhysics());
		System.out.println (user.getChemistry());
		System.out.println (user.getMaths());
		System.out.println (user.getCreatedBy());
		System.out.println (user.getModifiedBy());
		System.out.println (user.getCreatedDatetime());
		System.out.println (user.getModifiedDatetime());
		
		
	}
	
}
}
