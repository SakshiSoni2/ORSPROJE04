package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.util.EmailBuilder;
import in.co.rays.proj04.util.EmailMessage;
import in.co.rays.proj04.util.EmailUtility;
import in.co.rays.proj04.util.JDBCDataSource;

public class UserModel extends BaseModel<UserBean> {

	@Override
	public long add(UserBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;

		UserBean existBean = findByLogin(bean.getLogin());

		if (existBean != null) {
			throw new DuplicateRecordException("Login id already exists");
		}
		try {
		 	
			conn = JDBCDataSource.getConnection();

			conn.setAutoCommit(false);
		
			String sql = "insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
		
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			System.out.println(sql);

			pstmt.setLong(1, nextPK());
			pstmt.setString(2, bean.getFirstname());
			pstmt.setString(3, bean.getLastname());
			pstmt.setString(4, bean.getLogin());
			pstmt.setString(5, bean.getPassword());
			pstmt.setDate(6, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(7, bean.getMobileNo());
			pstmt.setLong(8, bean.getRoleId());
			pstmt.setString(9, bean.getGender());
			pstmt.setString(10, bean.getCreatedBy());
			pstmt.setString(11, bean.getModifiedBy());
			pstmt.setTimestamp(12, bean.getCreatedDatetime());
			pstmt.setTimestamp(13, bean.getModifiedDatetime());
			int i = pstmt.executeUpdate();
			System.out.println("record inserted successfully : " + i);
			conn.commit();
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean.getId();
	}

	@Override
	public void update(UserBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		try {
			conn=JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt=conn.prepareStatement("update"+getTable()+"set Firstname=?,Lastname=?,Login=?,Password=?,Dob=?,MobileNo=?,RoleId=?,Gender=?,CreatedBy=?,ModifiedBy=?, where Id=?");
			pstmt.setString(1, bean.getFirstname());
			pstmt.setString(2, bean.getLastname());
			pstmt.setString(3, bean.getLogin());
			pstmt.setString(4,bean.getPassword());
			pstmt.setDate(5, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(6, bean.getMobileNo());
			pstmt.setLong(7, bean.getRoleId());
			pstmt.setString(8, bean.getGender());
			pstmt.setString(9, bean.getCreatedBy());
			pstmt.setString(10, bean.getModifiedBy());
			pstmt.executeUpdate();
			conn.commit();
		}catch(SQLException e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
			
		}finally {
			JDBCDataSource.closeConnection(conn);
			
		}
		

	
	}

	@Override
	public String getTable() {
		
		return "st_user";
	}

	@Override
	public UserBean getBean() {
		
		return new UserBean();
	}

	@Override
	public String getWhereClause(UserBean bean) {
		    
		return null;
	}

	public UserBean authenticate(String login, String password) {
		UserBean bean = findByLogin(login);

		if (bean != null && bean.getPassword().equals(password)) {
			return bean;

		} else {

			return null;
		}
	}

	public Long registerUser(UserBean bean) {

		long id = add(bean);
		HashMap<String, String> map = new HashMap<String, String>();
		EmailMessage msg = new EmailMessage();

		map.put("login", bean.getLogin());
		map.put("password", bean.getPassword());

		msg.setTo(map.get("login"));
		msg.setSubject("User Rgistration Information");
		msg.setMessage(EmailBuilder.getUserRegistrationMessage(map));
		msg.setMessageType(EmailMessage.HTML_MSG);
		msg.setImagePath("C:/Users/HP/Downloads/WhatsApp Image 2026-11-18 at 4.41.45 PM.jpeg");
		EmailUtility.sendMail(msg);
		
		System.out.println("userRegister succesfully");

		return id;

	}

	public UserBean findByLogin(String login) {
		UserBean bean = findByUniqueColumn("login", login);
		return bean;

	}
	
		
	

}