package in.co.rays.proj04.test;

import java.sql.SQLXML;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.FacultyBean;
import in.co.rays.proj04.model.FacultyModel;

public class TestFaculty {

	public static void main(String[] args) throws ParseException {
		// add();
		// update();
		// delete();
		//list();
	}

	public static void add() throws ParseException {
		FacultyBean bean = new FacultyBean();
		FacultyModel model = new FacultyModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd");
		bean.setFirstname("ram");
		bean.setLastname("sharma");
		bean.setDob(sdf.parse("2008_09_02"));
		bean.setGender("male");
		bean.setMobileno("87654345678");
		bean.setEmail("ram@gmail.com");
		bean.setCollegeid(1l);
		bean.setCollegename("the oxford");
		bean.setCourseid(2l);
		bean.setCoursename("bca");
		bean.setSubjectid(3l);
		bean.setSubjectname("english");
		bean.setCreatedBy("ram");
		bean.setModifiedBy("ram");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		model.add(bean);
		System.out.println("succesfulyy add");

	}

	public static void update() throws ParseException {
		FacultyBean bean = new FacultyBean();
		FacultyModel model = new FacultyModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd");
		bean.setId(1);
		bean.setFirstname("gita");
		bean.setLastname("soni");
		bean.setDob(sdf.parse("2006_08_09"));
		bean.setMobileno("4567897654");
		bean.setEmail("gita@gmail.com");
		bean.setGender("female");
		bean.setCollegeid(2l);
		bean.setCollegename("the aahilya");
		bean.setCourseid(3l);
		bean.setCoursename("llb");
		bean.setSubjectid(4l);
		bean.setSubjectname("hindhi");
		bean.setCreatedBy("gita");
		bean.setModifiedBy("gita");
		model.update(bean);
		System.out.println("update successfully");
	}

	public static void list() {
		FacultyBean bean = new FacultyBean();
		FacultyModel model = new FacultyModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd");
		List<FacultyBean> list = model.list();
		for (FacultyBean user : list) {
			System.out.println(user.getId());
			System.out.println(user.getFirstname());
			System.out.println(user.getLastname());
			System.out.println(user.getDob());
			System.out.println(user.getGender());
			System.out.println(user.getMobileno());
			System.out.println(user.getEmail());
			System.out.println(user.getCourseid());
			System.out.println(user.getCoursename());
			System.out.println(user.getCollegeid());
			System.out.println(user.getCollegename());
			System.out.println(user.getSubjectid());
			System.out.println(user.getSubjectname());
			System.out.println(user.getCreatedBy());
			System.out.println(user.getModifiedBy());
			System.out.println(user.getCreatedDatetime());
			System.out.println(user.getModifiedDatetime());

		}
	}
}
