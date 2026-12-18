package com.rays.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.rays.bean.MarksheetBean;
import com.rays.util.JDBCDataSource;

public class MarksheetModel {

	public int nextPk() throws SQLException {

		Connection conn = null;
		int pk = 0;
		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement("select max(id) from marksheet");

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				pk = rs.getInt(1);
			}
			rs.close();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return pk + 1;

	}

	public void add(MarksheetBean bean) throws Exception {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("insert into marksheet values(?,?,?,?,?)");
			pstmt.setInt(1, nextPk());
			pstmt.setString(2, bean.getFirstname());
			pstmt.setString(3, bean.getLastname());
			pstmt.setString(4, bean.getRollno());
			pstmt.setString(5, bean.getMarks());

			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("recored inserted successfully: " + i);
		} catch (SQLException e) {
			e.printStackTrace();
			conn.rollback();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

	}

	public void update(MarksheetBean bean) throws Exception {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement(
					"update marksheet set firstName = ?, lastName = ?, rollno = ?, marks =? where id = ?");
			pstmt.setString(1, bean.getFirstname());
			pstmt.setString(2, bean.getLastname());
			pstmt.setString(5, bean.getRollno());
			pstmt.setString(6, bean.getMarks());
			pstmt.setInt(8, bean.getId());
			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("recored update successfully: " + i + " one row affected");

		} catch (SQLException e) {
			e.printStackTrace();
			conn.rollback();
		} finally {
			conn.close();
		}

	}

	public void delete(int id) {
		Connection conn = null;
		try {

			conn = JDBCDataSource.getConnection();

			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("delete from marksheet where id = ?");

			pstmt.setInt(1, id);

			int i = pstmt.executeUpdate();
			conn.commit();

			System.out.println("recored delete successfully: " + i + " one row affected");

		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	public List<MarksheetBean> search(MarksheetBean bean, int pageNo, int pageSize) throws Exception {
		List<MarksheetBean> list = new ArrayList<MarksheetBean>();
		Connection conn = null;
		StringBuffer sql = new StringBuffer("select * from marksheet where 1=1");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id = " + bean.getId());
			}
			if (bean.getFirstname() != null && bean.getFirstname().length() > 0) {
				sql.append(" and firstName like '" + bean.getFirstname() + "%'");
			}
			if (bean.getLastname() != null && bean.getLastname().length() > 0) {
				sql.append(" and lastName like '" + bean.getLastname() + "%'");
			}
		}
		if (bean.getRollno() != null && bean.getRollno().length() > 0) {
			sql.append(" and rollno like '" + bean.getRollno() + "%'");
		}

		if (bean.getMarks() != null && bean.getMarks().length() > 0) {
			sql.append(" and Marks like '" + bean.getMarks() + "%'");
		}

		if (pageSize > 0) {
			int index = (pageNo - 1) * pageSize;
			sql.append(" limit " + index + ", " + pageSize);
		}

		System.out.println("sql ===> " + sql.toString());

		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement(sql.toString());

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new MarksheetBean();
				bean.setId(rs.getInt("id"));
				System.out.println("Iddd--------------" + bean.getId());
				bean.setFirstname(rs.getString("firstName"));
				bean.setLastname(rs.getString("lastName"));
				bean.setRollno(rs.getString("rollno"));
				bean.setMarks(rs.getString("marks"));

				list.add(bean);
				System.out.println(bean);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return list;
	}

}