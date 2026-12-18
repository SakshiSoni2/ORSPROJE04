package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import in.co.rays.proj04.bean.RoleBean;
import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.model.RoleModel;
import in.co.rays.proj04.model.UserModel;

public class Testrole {
	public static void main(String[] args) {
		 //add();
		// delete();
		//update();
		//list();
		findByPK();
		
	}

	private static void delete() {
		RoleBean bean = new RoleBean();
		RoleModel md = new RoleModel();
		md.delete(1);
		System.out.println("Data Delete  successfuly");
	}

	private static void add() {
		RoleBean bean = new RoleBean();
		RoleModel md = new RoleModel();
		bean.setName("sakshi");
		bean.setDescription("soni");
		bean.setCreatedBy("tcs");
		bean.setModifiedBy("hr");
		bean.setCreatedDatetime(new Timestamp(System.currentTimeMillis()));
		bean.setModifiedDatetime(new Timestamp(System.currentTimeMillis()));
		md.add(bean);
		System.out.println("add role succefully");
	}

	private static void findByName() {
		RoleBean bean = new RoleBean();
		RoleModel model = new RoleModel();
		bean.getId();
		bean.getName();
		bean.getCreatedBy();
		bean.getModifiedBy();
		bean.getCreatedDatetime();
		bean.getModifiedDatetime();
		model.add(bean);
		System.out.print(bean);
	}

	private static void list() {
		RoleBean bean = new RoleBean();
		RoleModel md = new RoleModel();
		
		List<RoleBean> list = md.list();
		for (RoleBean role : list) {
			System.out.println("ID: " + role.getId());
			System.out.println("NAME :" + role.getName());
			System.out.println("DESCRIPTION :" + role.getDescription());
System.out.println ("CRETATEDBY : "+role.getCreatedBy() );
System.out.println ("MODIFIEDBY :" +role.getModifiedBy());
System.out.println ("CREATEDDATETIME : "+role.getCreatedDatetime());
System.out.println ("MODIFIEDEDATETIME :"+role.getModifiedDatetime());
		}
	}
	private static void update() {
		
		RoleBean bean = new RoleBean();
		RoleModel model= new RoleModel ();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		bean.setId(1);
	bean.setName("ram");
	bean.setDescription("kaal");
	bean.setCreatedBy("ram");
	bean.setModifiedBy("ram");
	
	bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
	bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
	model.update(bean);
	System.out.println ("update date successfully");
	
	}

private static  void findByPK() {
	RoleBean bean = new RoleBean ();
	RoleModel model= new RoleModel ();
	
	model.findByPK(3);
	if(bean !=null) {
		System.out.println (bean .getName());
		System.out.println (bean.getDescription());
	}else {
		System.out.println("recored not found");
	}
}


	
		
			
		
		}

