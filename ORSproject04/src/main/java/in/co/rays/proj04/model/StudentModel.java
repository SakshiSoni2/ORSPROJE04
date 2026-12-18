package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj04.bean.StudentBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class StudentModel extends BaseModel<StudentBean> {

	@Override
	public long add(StudentBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, nextPK());
			pstmt.setString(2, bean.getFirstname());
			pstmt.setString(3, bean.getLastname());
			pstmt.setDate(4, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(5, bean.getGender());
			pstmt.setString(6, bean.getMobileno());
			pstmt.setString(7, bean.getEmail());
			pstmt.setLong(8, bean.getCollegeid());
			pstmt.setString(9, bean.getCollegename());
			pstmt.setString(10, bean.getCreatedBy());
			pstmt.setString(11, bean.getModifiedBy());
			pstmt.setTimestamp(12, bean.getCreatedDatetime());
			pstmt.setTimestamp(13, bean.getModifiedDatetime());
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
	public void update(StudentBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("update" + getTable() + "set"
					+ "first_name=?,last_name=?,dob=?,gender=?,mobile_no=?,email=?,college_id=?,"
					+ "college_name=?,created_by=?,modified_by=?,modified_datetime=?");
			pstmt.setLong(1, nextPK());
			pstmt.setString(2, bean.getFirstname());
			pstmt.setString(3, bean.getLastname());
			pstmt.setDate(4, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(5, bean.getGender());
			pstmt.setString(6, bean.getMobileno());
			pstmt.setString(7, bean.getEmail());
			pstmt.setLong(8, bean.getCollegeid());
			pstmt.setString(9, bean.getCollegename());
			pstmt.setString(10, bean.getCreatedBy());
			pstmt.setString(11, bean.getModifiedBy());
			pstmt.setTimestamp(12, bean.getCreatedDatetime());
			pstmt.setTimestamp(13, bean.getModifiedDatetime());
			pstmt.executeUpdate();
			conn.commit();
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

	}

	@Override
	public String getTable() {

		return "st_student";
	}

	@Override
	public StudentBean getBean() {

		return null;
	}

	@Override
	public String getWhereClause(StudentBean bean) {
		StringBuffer sql = new StringBuffer("");
		if (bean != null) {
			sql.append(" and id " + bean.getId());

		}
		if (bean.getFirstname() != null && bean.getFirstname().length() > 0) {
			sql.append(" and firstname like '" + bean.getFirstname());

		}
		if (bean.getLastname() != null && bean.getLastname().length() > 0) {
			sql.append(" and lastname like '" + bean.getLastname());
		}

		if (bean.getDob() != null) {
			sql.append(" and dob = '" + new java.sql.Date(bean.getDob().getTime()) + "'");
		}
		if (bean.getGender() != null && bean.getGender().length() > 0) {
			sql.append(" and gender like '" + bean.getGender());

		}
		if (bean.getMobileno() != null && bean.getMobileno().length() > 0) {
			sql.append(" and mobileno like '" + bean.getMobileno());
		}
		if (bean.getEmail() != null && bean.getEmail().length() > 0) {
			sql.append(" and email like '" + bean.getEmail());
		}
		if (bean != null) {
			sql.append(" and collegeid " + bean.getCollegeid());

		}
		if (bean.getCollegename() != null && bean.getCollegename().length() > 0) {
			sql.append(" and collegename like '" + bean.getCollegename());

		}
		return null;
	}

}
