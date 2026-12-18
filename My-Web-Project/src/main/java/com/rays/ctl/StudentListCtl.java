package com.rays.ctl;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rays.bean.StudentBean;
import com.rays.bean.UserBean;
import com.rays.model.StudentModel;

@WebServlet("/StudentListCtl")

public class StudentListCtl extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		StudentModel model = new StudentModel();
		StudentBean bean = new StudentBean();

		int pageNo = 1;
		int pageSize = 5;
		try {
			List<StudentBean> list = model.search(bean, pageNo, pageSize);
			request.setAttribute("list", list);
			request.setAttribute("pageNo", pageNo);
			request.setAttribute("pageSize", pageSize);
		} catch (Exception e) {
			e.printStackTrace();
		}

		RequestDispatcher rd = request.getRequestDispatcher("StudentList.jsp");
		rd.forward(request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		StudentModel model = new StudentModel();
		StudentBean bean = new StudentBean();
		String op = request.getParameter("operation");
		System.out.println("pageNo from view: " + request.getParameter("pageNo"));
		int pageNo = Integer.parseInt(request.getParameter("pageNo"));
		System.out.println("pageNo after parse: " + pageNo);
		int pageSize = 5;

		if (op.equals("previous")) {
			System.out.println("in previous");
			pageNo--;
			System.out.println("pageNo: " + pageNo);
		}

		if (op.equals("next")) {
			System.out.println("in next");
			pageNo++;
			System.out.println("pageNo: " + pageNo);
		}

		try {
			List<StudentBean> list = model.search(bean, pageNo, pageSize);
			request.setAttribute("list", list);
			request.setAttribute("pageNo", pageNo);
			request.setAttribute("pageSize", pageSize);
			System.out.println(pageNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		RequestDispatcher rd = request.getRequestDispatcher("StudentList.jsp");
		rd.forward(request, response);
	}

}
