package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj04.bean.SubjectBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class SubjectModel extends BaseModel<SubjectBean> {

	@Override
	public long add(SubjectBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?)" );
			pstmt.setLong(1, nextPK());
			pstmt.setString(2,bean.getName());
			pstmt.setLong(3, bean.getCourseid());
			pstmt.setString(4, bean.getCoursename());
			pstmt.setString(5, bean.getDescripation());
			pstmt.setString(6, bean.getCreatedBy());
			pstmt.setString(7, bean.getModifiedBy());
			pstmt.setTimestamp(8, bean.getCreatedDatetime());
			pstmt.setTimestamp(9, bean.getModifiedDatetime());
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
	public void update(SubjectBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(
					"update " + getTable() + " set course_id=?,course_name=?,descripation=?,created_by=?,modified_by=? where id=?");
			
			pstmt.setLong(1, bean.getCourseid());
			pstmt.setString(2, bean.getCoursename());
			pstmt.setString(3, bean.getDescripation());
			pstmt.setString(4, bean.getCreatedBy());
			pstmt.setString(5, bean.getModifiedBy());
			
			pstmt.setLong(6, nextPK());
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

		return "st_subject";
	}

	@Override
	public SubjectBean getBean() {

		return new SubjectBean();
	}

	@Override
	public String getWhereClause(SubjectBean bean) {
		StringBuffer sql = new StringBuffer("");
		if (bean != null) {
			sql.append(" and  id " + bean.getId());
		}
			if(bean.getName() !=null&&bean.getName().length()>0) {
				sql.append(" and name like '" + bean.getName()+"%'");
			
		}
		if (bean != null) {
			sql.append(" and courseid " + bean.getCourseid());

		}
		if (bean.getCoursename() != null && bean.getCoursename().length() > 0) {
			sql.append(" and coursename like '" + bean.getCoursename() + "%'");
		}
		if(bean.getDescripation() !=null&&bean.getDescripation().length()>0) {
			sql.append(" and descripation like '"+bean.getDescripation()+"%'");
		}
		
		return null;
	}

}
