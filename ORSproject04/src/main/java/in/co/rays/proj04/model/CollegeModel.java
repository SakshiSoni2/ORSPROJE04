package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj04.bean.CollegeBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class CollegeModel extends BaseModel<CollegeBean> {
	@Override
	public long add(CollegeBean bean) {

		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " value(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setInt(1, nextPK());
			pstmt.setString(2, bean.getName());
			pstmt.setString(3, bean.getAddress());
			pstmt.setString(4, bean.getState());
			pstmt.setString(5, bean.getCity());
			pstmt.setString(6, bean.getPhoneno());
			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());
			pstmt.executeUpdate();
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
	
	public void update(CollegeBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			
			// Query me 8 placeholders (?) hain
			PreparedStatement pstmt = conn.prepareStatement("UPDATE " + getTable() 
					+ " SET Name = ?, Address = ?, State = ?, City = ?, PhoneNo = ?, CreatedBy = ?, ModifiedBy = ? WHERE id = ?");
			
			// Yahan 1 se lekar 8 tak poore parameters set hone chahiye:
			pstmt.setString(1, bean.getName());       
			pstmt.setString(2, bean.getAddress());   
			pstmt.setString(3, bean.getState());     
			pstmt.setString(4, bean.getCity());      
			pstmt.setString(5, bean.getPhoneno());   
			pstmt.setString(6, bean.getCreatedBy()); 
			pstmt.setString(7, bean.getModifiedBy());
			pstmt.setLong(8, bean.getId());          
			
			pstmt.executeUpdate();
			conn.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);

		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getTable() {

		return "st_college";
	}

	@Override
	public CollegeBean getBean() {

		return new CollegeBean();
	}

	@Override
	public String getWhereClause(CollegeBean bean) {
		StringBuffer sql = new StringBuffer("");
		if (bean != null) {
			sql.append("and id =" + bean.getId());

		}
		if (bean.getName() != null && bean.getName().length() > 0) {
			sql.append("and name like '" + bean.getName() + "%'");
		}
		if (bean.getAddress() != null && bean.getAddress().length() > 0) {
			sql.append("and address like'" + bean.getAddress() + "%'");
		}
		if (bean.getState() != null && bean.getState().length() > 0) {
			sql.append("and state like'" + bean.getState() + "%'");
		}
		if (bean.getCity() != null && bean.getCity().length() > 0) {
			sql.append("and City like'" + bean.getCity() + "%'");
		}
		if (bean.getPhoneno() != null && bean.getPhoneno().length() > 0) {
			sql.append("and phoneno like'" + bean.getPhoneno() + "%'");
		}
	
	if (bean.getCreatedBy() != null && bean.getCreatedBy().length() > 0) {
		sql.append("and createdBy like'" + bean.getCreatedBy() + "%'");
	}
		return sql.toString();
	}

}
