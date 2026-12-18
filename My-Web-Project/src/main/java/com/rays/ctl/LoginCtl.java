package com.rays.ctl;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.rays.model.UserModel;
import com.rays.bean.UserBean;
//request aayi 
@WebServlet("/LoginCtl")
public class LoginCtl extends HttpServlet {
//do get chali
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String op = request.getParameter("operation");

		if (op != null) {
			HttpSession session = request.getSession();
			session.invalidate(); 
		}
//forword view par huaa
		
		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		rd.forward(request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		HttpSession session = request.getSession();
//request.getparameter data ko get karta he ctl pe 
		String loginId = request.getParameter("loginId");
		String password = request.getParameter("password");

		try {
			bean = model.authenticate(loginId, password);
//yaha par if else se massg print hoga (request.setattribute )ki methode se
			if (bean != null) {
				session.setAttribute("user", bean);
				response.sendRedirect("WelcomeCtl");
				return;
			} else {
				request.setAttribute("errorMsg", "invalid login or password");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
//and den forword loginview 
		
		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		rd.forward(request, response);

	}

}