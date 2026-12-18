package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.model.UserModel;

public class TestUser {
	public static void main(String[] args) throws ParseException {
		registeruser();
		// List();
		// delete();
		// update();

	}

	private static void Registeruser() throws ParseException {
		UserBean bean = new UserBean();
		UserModel model = new UserModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		bean.setFirstname("sakshi");
		bean.setLastname("soni");
		bean.setLogin("madhurdhimole@gmail.com");
		bean.setPassword("sakshi");
		bean.setDob(sdf.parse("2026-02-02"));
		bean.setMobileNo("0984873645");
		bean.setRoleId(2L);
		bean.setGender("Female");
		bean.setCreatedBy("admin");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		model.registerUser(bean);
	}


	public static void List() {
		UserBean bean = new UserBean();
		UserModel model = new UserModel();
		List<UserBean> list = model.list();
		for (UserBean user : list) {
			System.out.println("ID : " + user.getId());
			System.out.println("Firstname :" + user.getFirstname());
			System.out.println("LastName :" + user.getLastname());
			System.out.println("Login :" + user.getLogin());
			System.out.println("Password :" + user.getPassword());
			System.out.println("Dob :" + user.getDob());
			System.out.println("Mobile no :" + user.getMobileNo());
			System.out.println("roleid :" + user.getRoleId());
			System.out.println("gender :" + user.getGender());
			System.out.println("Createdby :" + user.getCreatedBy());
			System.out.println("Modeified :" + user.getModifiedBy());
			System.out.println("createdatetime :" + user.getCreatedDatetime());
			System.out.println("modifieddatetime :" + user.getModifiedDatetime());

		}
	}

	private static void delete() {
		UserBean bean = new UserBean();
		UserModel model = new UserModel();

		model.delete(1);
		System.out.println("data delete succecfully");

	}

	private static void update() throws ParseException {
		UserBean bean = new UserBean();
		UserModel model = new UserModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		model.update(bean);
		bean.setId(1);
		bean.setFirstname("ram");
		bean.setLastname("kaal");
		bean.setLogin("ram@gmail.com");
		bean.setPassword("ram");
		bean.setDob(sdf.parse("2026-02-02"));
		bean.setMobileNo("98765435678");
		bean.setCreatedBy("admin");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		model.update(bean);
		System.out.println("update date successfully");

	}

	private static void registeruser() throws ParseException {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		bean.setFirstname("sakshi");
		bean.setLastname("soni");
		bean.setLogin("sakshisoni20082@gmail.com");
		bean.setPassword("kavisoni");
		bean.setDob(sdf.parse("2008-13-14"));
		bean.setMobileNo("87656789273");
		bean.setRoleId(2L);
		bean.setGender("female");

		bean.setCreatedBy("Admin");
		bean.setModifiedBy("Admin");

		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		model.registerUser(bean);

	}

}
