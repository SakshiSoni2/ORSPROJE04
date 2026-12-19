package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.CourseBean;
import in.co.rays.proj04.model.CourseModel;

public class TestCourse {
	public static void main(String[] args) {
		//add();
		//update();
		//list();
		//delete();
	}

	public static void add() {
		CourseBean bean = new CourseBean();
		CourseModel model = new CourseModel();

		bean.setName("6");
		bean.setDuration("admin");
		bean.setCreatedBy("raam");
		bean.setModifiedBy("raam");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		model.add(bean);
		System.out.println("add succesfully");
	}
public static void update() {
	CourseBean bean = new CourseBean ();
    CourseModel model = new CourseModel ();
    bean.setId(1);
    bean.setName("sakshi");
	bean.setDuration("admin");
	bean.setCreatedBy("sakshi");
	bean.setModifiedBy("sakshi");
	bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
	bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
	model.update(bean);
	System.out.println ("update succesfully");
}
public static void list() {
	CourseBean bean = new CourseBean ();
	CourseModel model = new CourseModel ();
	List<CourseBean>list=model.list();
	for(CourseBean user:list) {
		System.out.println (user.getId());
		System.out.println(user.getName());
		System.out.println (user.getDuration());
		System.out.println(user.getCreatedBy());
		System.out.println (user.getModifiedBy());
		System.out.println(user.getCreatedDatetime());
		System.out.println(user.getModifiedDatetime());
		
	}
}
	private  static  void delete() {
		CourseBean bean = new CourseBean ();
		CourseModel model = new CourseModel();
		model.delete(1);
		System.out.println ("delete succecfullyyy");
	}

}
