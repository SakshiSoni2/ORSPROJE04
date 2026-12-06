package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.CollegeBean;
import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.model.CollegeModel;
import in.co.rays.proj04.model.UserModel;

public class TestCollege {
	public static void main(String[] args) throws ParseException {
		// add();
		// update();
		// delete();
        //List();
	}

	public static void add() {
		CollegeBean bean = new CollegeBean();
		CollegeModel model = new CollegeModel();

		bean.setName("kalu");
		bean.setAddress("it park");
		bean.setState("Mp");
		bean.setCity("indore");
		bean.setPhoneno("3465445673");
		bean.setCreatedBy("kaalu");
		bean.setModifiedBy("kaalu");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		model.add(bean);
		System.out.println("Recored Added Successsfully");
	}

	private static void delete() {
		CollegeBean bean = new CollegeBean();
		CollegeModel model = new CollegeModel();
		model.delete(1);
		System.out.println("delete data suceccfully");
	}
private static void update () {
	CollegeBean bean = new CollegeBean ();
	CollegeModel model = new CollegeModel ();
	bean.setId(2);
	bean.setName("gita");
	bean.setAddress("it park");
	bean.setState("Mp");
	bean.setCity("indore");
	bean.setPhoneno("34654456732");
	bean.setCreatedBy("kaalu");
	bean.setModifiedBy("kaalu");
	bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
	bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
	model .update(bean);
	System.out.println ("data update succeccfully");
	
}
public static void List() {
	CollegeBean bean = new CollegeBean ();
	CollegeModel model = new CollegeModel ();
	List<CollegeBean> list = model.list();
	for (CollegeBean coll : list) {
		System.out.println (coll.getId());
		System.out.println (coll.getName());
		System.out.println (coll.getAddress());
		System.out.println (coll.getCity());
		System.out.println (coll.getState());
		System.out.println (coll.getPhoneno());
		System.out.println(coll.getCreatedBy());
		System.out.println (coll.getModifiedBy());
		System.out.println (coll.getCreatedDatetime());
		System.out.println (coll.getModifiedDatetime());
		}
}}
