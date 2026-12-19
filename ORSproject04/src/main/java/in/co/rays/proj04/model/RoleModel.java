package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj04.bean.RoleBean;
import in.co.rays.proj04.util.JDBCDataSource;

public class RoleModel extends BaseModel<RoleBean> {
	@Override
	public void update(RoleBean bean) {
		Connection conn = null;

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(
					"update " + getTable() + " set Name=?,Description =?,Created_By=?,Modified_By=? Where id = ?");
			pstmt.setString(1, bean.getName());
			pstmt.setString(2, bean.getDescription());
			pstmt.setString(3, bean.getCreatedBy());
			pstmt.setString(4, bean.getModifiedBy());
			pstmt.setLong(5, bean.getId());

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
		return "st_role";

	}

	@Override
	public RoleBean getBean() {
		return new RoleBean();
	}
	

	@Override
	public long add(RoleBean bean ) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();

			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO " + getTable() + " VALUES (?,?,?,?,?,?,?)");

			pstmt.setInt(1, nextPK());
			pstmt.setString(2, bean.getName());
			pstmt.setString(3, bean.getDescription());
			pstmt.setString(4, bean.getCreatedBy());
			pstmt.setString(5, bean.getModifiedBy());
			pstmt.setTimestamp(6, bean.getCreatedDatetime());
			pstmt.setTimestamp(7, bean.getModifiedDatetime());

			pstmt.executeUpdate();
			conn.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);

		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean.getId();
	}

	public RoleBean findByName(String name) {
		RoleBean bean = findByUniqueColumn("name", name);
		return bean;

	}

	@Override
	public String getWhereClause(RoleBean bean) {
		StringBuffer sql = new StringBuffer("");
		if (bean != null) {
			sql.append("and id =" + bean.getId());

		}
		if (bean.getName() != null && bean.getName().length() > 0) {
			sql.append("and name like '" + bean.getName() + "%'");
		}
		if (bean.getDescription() != null && bean.getDescription().length() > 0) {
			sql.append("and description like'" + bean.getDescription() + "%'");
		}

		return sql.toString();
	}
}