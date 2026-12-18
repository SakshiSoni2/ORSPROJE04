package com.rays.ctl;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

@WebServlet("/ForgetPasswordCtl")
public class ForgetPasswordCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ServletUtility.forward("ForgetPassword.jsp", req, resp);
	}


@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

    UserModel model = new UserModel();

    String login = req.getParameter("login");

    try {
        UserBean bean = model.findByLogin(login);

        if (bean != null) {
            req.setAttribute("password", bean.getPassword());
        } else {
            req.setAttribute("errorMsg", "User not found");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    ServletUtility.forward("ForgetPassword.jsp", req, resp);
}

}
