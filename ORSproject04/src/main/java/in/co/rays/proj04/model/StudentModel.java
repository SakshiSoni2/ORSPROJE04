package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj04.bean.StudentBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class StudentModel extends BaseModel<StudentBean>{

	@Override
	public long add(StudentBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn =null;
		try {
			conn=JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt= conn.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, nextPK());
			pstmt.setString(2, bean.getFirstname());
			pstmt.setString(3, bean.getLastname());
			pstmt.setDate(4, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(5,bean.getGender());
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
		
		return null;
	}

}
