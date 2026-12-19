package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.SubjectBean;
import in.co.rays.proj04.bean.TimeTableBean;
import in.co.rays.proj04.model.SubjectModel;
import in.co.rays.proj04.model.TimeTableModel;

public class TestTimeTable {
	public static void main (String[]args) throws ParseException {
		//add();
		//update();
		//delete();
		list();
	}
public static void add() throws ParseException {
	TimeTableBean bean = new TimeTableBean();
	TimeTableModel model = new TimeTableModel();
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd");
	bean.setId(1);
	bean.setSemester("firstseme");
	bean.setDescripation("admin");
	bean.setExamdate((sdf.parse("2003_09_03")));
	bean.setExamtime("6:00");
	bean.setCourseid(234l);
	bean.setCoursename("BCA");
	bean.setSubjectid(231l);
	bean.setSubjectname("opretingSystem");
	bean.setCreatedBy("raam");
	bean.setModifiedBy("raam");
	bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
	bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
	model.add(bean);
	System.out.println ("add seccesfulyyyy");
	
}
public static void update () throws ParseException {
	TimeTableBean bean =  new TimeTableBean ();
	TimeTableModel model = new TimeTableModel ();
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd");
	bean.setId(1);
	bean.setSemester("third");
	bean.setDescripation("raam");
	bean.setExamdate((sdf.parse("2003_09_03")));
	bean.setExamtime("6:00");
	bean.setCourseid(456l);
	bean.setCoursename("arts");
	bean.setSubjectid(878l);
	bean.setSubjectname("understanding");
	bean.setCreatedBy("admin");
	bean.setModifiedBy("admin");
	bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
	bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
	model.update(bean);
	System.out.println ("update seccesfullyyyy");
	
}
public static void delete() {
	TimeTableBean bean =  new TimeTableBean ();
	TimeTableModel model = new TimeTableModel ();
	model.delete(1);
	System.out.println("delete sueccessfullyy");
}
public  static void list() {
	TimeTableBean bean = new TimeTableBean ();
	TimeTableModel model =  new TimeTableModel();
	List<TimeTableBean>list=model.list();
	for(TimeTableBean user :list) {
		System.out.println(user.getId());
		System.out.println(user.getSemester());
		System.out.println(user.getDescripation());
		System.out.println (user.getCourseid());
		System.out.println (user.getCoursename());
		System.out.println (user.getSubjectid());
		System.out.println (user.getCreatedBy());
		
	}
}
}
