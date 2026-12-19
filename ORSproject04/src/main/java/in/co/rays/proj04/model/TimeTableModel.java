package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj04.bean.BaseBean;
import in.co.rays.proj04.bean.TimeTableBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class TimeTableModel extends BaseModel<TimeTableBean> {

	@Override
	public long add(TimeTableBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?,?,?,?)" );
			pstmt.setLong(1, nextPK());
			pstmt.setString(2, bean.getSemester());
			pstmt.setString(3, bean.getDescripation());
			pstmt.setDate(4, new java.sql.Date(bean.getExamdate().getTime()));
			pstmt.setString(5, bean.getExamtime());
			pstmt.setLong(6, bean.getCourseid());
			pstmt.setString(7, bean.getCoursename());
			pstmt.setLong(8, bean.getSubjectid());
			pstmt.setString(9, bean.getSubjectname());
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
	public void update(TimeTableBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		try {
			conn=JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(" update" + getTable()
					+ "set semester=?,descripation=?,exam_date=?,exam_time=?,course_id=?,course_name=?,subject_id=?,subject_name=?,created_by=?, modified_by=? where id=? ");
			
			pstmt.setString(1, bean.getSemester());
			pstmt.setString(2, bean.getDescripation());
			pstmt.setDate(3, new java.sql.Date(bean.getExamdate().getTime()));
			pstmt.setString(4, bean.getExamtime());
			pstmt.setLong(5, bean.getCourseid());
			pstmt.setString(6, bean.getCoursename());
			pstmt.setLong(7, bean.getSubjectid());
			pstmt.setString(8, bean.getSubjectname());
			pstmt.setString(9, bean.getCreatedBy());
			pstmt.setString(10, bean.getModifiedBy());
			pstmt.setTimestamp(11, bean.getCreatedDatetime());
			pstmt.setTimestamp(12, bean.getModifiedDatetime());
			pstmt.setLong(13, nextPK());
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

		return "st_timetable";
	}

	@Override
	public TimeTableBean getBean() {

		return  new TimeTableBean();
	}

	@Override
	public String getWhereClause(TimeTableBean bean) {
		StringBuffer sql = new StringBuffer("");
		if (bean != null) {
			sql.append("and id " + bean.getId());

		}
		if (bean.getSemester() != null && bean.getSemester().length() > 0) {
			sql.append(" and semester like '" + bean.getSemester() + "%'");

		}
		if (bean.getDescripation() != null && bean.getDescripation().length() > 0) {
			sql.append(" and descripation like '" + bean.getDescripation() + "%'");
		}
		if (bean.getExamdate() != null) {
			sql.append(" and examdate = '" + new java.sql.Date(bean.getExamdate().getTime()) + "'");
		}
		if (bean.getExamtime() != null && bean.getExamtime().length() > 0) {
			sql.append(" and examtime like '" + bean.getExamtime() + "%'");
		}
		if (bean != null) {
			sql.append(" and courseid " + bean.getCourseid());

		}
		if (bean.getCoursename() != null && bean.getCoursename().length() > 0) {
			sql.append(" and coursename like '" + bean.getCoursename() + "%'");
		}
		if (bean != null) {
			sql.append(" and subjectid " + bean.getSubjectid());

		}
		if (bean.getSubjectname() != null && bean.getSubjectname().length() > 0) {
			sql.append(" and subjectname like '" + bean.getSubjectname() + "%'");

		}
		return null;
	}

}