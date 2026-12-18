package com.rays.ctl;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rays.bean.MarksheetBean;
import com.rays.model.MarksheetModel;
@WebServlet("/MarksheetCtl")
public class MarksheetCtl extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher rd = request.getRequestDispatcher("MarksheetView.jsp");
		rd.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		MarksheetBean bean = new MarksheetBean();
		MarksheetModel model = new MarksheetModel();

		String firstName = request.getParameter("firstName");
		String lastName = request.getParameter("lastName");
		String Rollno = request.getParameter("rollno");
		
		String Marks = request.getParameter("marks");
		
		
		
		try {
			bean.setFirstname(firstName);
			bean.setLastname(lastName);
			bean.setRollno(Rollno);
			bean.setMarks(Marks);
			
			

			model.add(bean);
			request.setAttribute("succMsg", "user saved successully");
		} catch (Exception e) {
			e.printStackTrace();
		}

		RequestDispatcher rd = request.getRequestDispatcher("MarksheetView.jsp");
		rd.forward(request, response);
	}

}


