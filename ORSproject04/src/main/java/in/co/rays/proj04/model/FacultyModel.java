package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;

import in.co.rays.proj04.bean.FacultyBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class FacultyModel extends BaseModel<FacultyBean> {

	@Override
	public long add(FacultyBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + "Values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, nextPK());
			pstmt.setString(2, bean.getFirstname());
			pstmt.setString(3, bean.getLastname());
			pstmt.setDate(4, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(5, bean.getGender());
			pstmt.setString(6, bean.getMobileno());
			pstmt.setString(7, bean.getEmail());
			pstmt.setLong(8, bean.getCollegeid());
			pstmt.setString(9, bean.getCollegename());
			pstmt.setLong(10, bean.getCourseid());
			pstmt.setString(11, bean.getCoursename());
			pstmt.setLong(12, bean.getSubjectid());
			pstmt.setString(13, bean.getSubjectname());
			pstmt.setString(14, bean.getCreatedBy());
			pstmt.setString(15, bean.getModifiedBy());
			pstmt.setTimestamp(16, bean.getCreatedDatetime());
			pstmt.setTimestamp(17, bean.getModifiedDatetime());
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
	public void update(FacultyBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("update" + getTable()
					+ "set first_name=?,last_name=?, dob=?, gender =?,mobile_no=?,email=?,college_id=?,college_name=?, course_id=?,course_name=?,subject_id=?,subject_name=?,created_by=?,modified_by=?,modified_datetime=? ");
			pstmt.setLong(1, nextPK());
			pstmt.setString(2, bean.getFirstname());
			pstmt.setString(3, bean.getLastname());
			pstmt.setDate(4, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(5, bean.getGender());
			pstmt.setString(6, bean.getMobileno());
			pstmt.setString(7, bean.getEmail());
			pstmt.setLong(8, bean.getCollegeid());
			pstmt.setString(9, bean.getCollegename());
			pstmt.setLong(10, bean.getCourseid());
			pstmt.setString(11, bean.getCoursename());
			pstmt.setLong(12, bean.getSubjectid());
			pstmt.setString(13, bean.getSubjectname());
			pstmt.setString(14, bean.getCreatedBy());
			pstmt.setString(15, bean.getModifiedBy());
			pstmt.setTimestamp(16, bean.getCreatedDatetime());
			pstmt.setTimestamp(17, bean.getModifiedDatetime());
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

		return null;
	}

	@Override
	public FacultyBean getBean() {

		return null;
	}

	@Override
	public String getWhereClause(FacultyBean bean) {
		StringBuffer sql = new StringBuffer("");
		if (bean != null) {
			sql.append(" and id" + bean.getId());
		}
		if (bean.getFirstname() != null && bean.getFirstname().length() > 0) {
			sql.append(" and firstname like '" + bean.getFirstname() + "%'");
		}
		if (bean.getLastname() != null && bean.getLastname().length() > 0) {
			sql.append(" and lastname like '" + bean.getLastname() + "%'");

		}
		if (bean.getDob() != null) {
			sql.append(" and dob = '" + new java.sql.Date(bean.getDob().getTime()) + "'");

		}
		if (bean.getGender() != null && bean.getGender().length() > 0) {
			sql.append(" and gender like '" + bean.getGender() + "%'");
		}
		if (bean.getMobileno() != null && bean.getMobileno().length() > 0) {
			sql.append(" and mobileno like '" + bean.getMobileno() + "%'");
		}
		if (bean.getEmail() != null && bean.getEmail().length() > 0) {
			sql.append(" and email like '" + bean.getEmail() + "%'");

		}
		if (bean != null) {
			sql.append(" and collegeid" + bean.getCollegeid());

		}
		if (bean.getCollegename() != null && bean.getCollegename().length() > 0) {
			sql.append(" and collegename like '" + bean.getCollegename() + "%'");

		}
		if (bean != null) {
			sql.append(" and courseid " + bean.getCourseid());
		}
		if (bean.getCoursename() != null && bean.getCoursename().length() > 0) {
			sql.append(" and coursename like '" + bean.getCollegename() + "%'");
		}
		if (bean != null) {
			sql.append(" and subjectid " + bean.getSubjectid());

		}
		if (bean.getSubjectname() != null && bean.getSubjectname().length() > 0) {
			sql.append(" and subjectname " + bean.getSubjectname());
		}

		return null;
	}

}
