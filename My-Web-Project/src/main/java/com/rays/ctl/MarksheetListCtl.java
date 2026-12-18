package com.rays.ctl;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rays.bean.MarksheetBean;
import com.rays.model.MarksheetModel;

@WebServlet("/MarksheetListCtl")
public class MarksheetListCtl extends HttpServlet {

    private static final int PAGE_SIZE = 5;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        MarksheetBean bean = new MarksheetBean();

        loadMarksheetList(request, response, 1, bean);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        MarksheetModel model = new MarksheetModel();
        MarksheetBean bean = new MarksheetBean();

        String op = request.getParameter("operation");
        String[] ids = request.getParameterValues("ids");

        int pageNo = 1;

        try {
            pageNo = Integer.parseInt(request.getParameter("pageNo"));
        } catch (NumberFormatException e) {
            pageNo = 1;
        }

        if (pageNo < 1) {
            pageNo = 1;
        }

        // Previous button
        if ("previous".equals(op)) {

            if (pageNo > 1) {
                pageNo--;
            }

        }

        // Next button
        else if ("next".equals(op)) {

            pageNo++;

        }

        // Search button
        else if ("search".equals(op)) {

            pageNo = 1;

            String firstName = request.getParameter("firstName");

            if (firstName != null && !firstName.trim().isEmpty()) {
                bean.setFirstname(firstName.trim());
            }

        }

        // Delete button
        else if ("delete".equalsIgnoreCase(op)) {

            if (ids != null && ids.length > 0) {

                try {

                    for (String id : ids) {
                        model.delete(Integer.parseInt(id));
                    }

                    request.setAttribute(
                        "successMsg",
                        "Record deleted successfully"
                    );

                } catch (Exception e) {

                    e.printStackTrace();

                    request.setAttribute(
                        "errorMsg",
                        "Record not deleted"
                    );
                }

            } else {

                request.setAttribute(
                    "errorMsg",
                    "Please select at least one record to delete"
                );
            }
        }

        loadMarksheetList(request, response, pageNo, bean);
    }

   
    private void loadMarksheetList(
            HttpServletRequest request,
            HttpServletResponse response,
            int pageNo,
            MarksheetBean bean)
            throws ServletException, IOException {

        MarksheetModel model = new MarksheetModel();

        if (pageNo < 1) {
            pageNo = 1;
        }

        try {

            List<MarksheetBean> list =
                    model.search(bean, pageNo, PAGE_SIZE);

            // Handle last page
            if (list != null && list.isEmpty() && pageNo > 1) {

                pageNo--;

                list = model.search(bean, pageNo, PAGE_SIZE);
            }

            request.setAttribute("list", list);
            request.setAttribute("pageNo", pageNo);
            request.setAttribute("pageSize", PAGE_SIZE);

            if (list == null || list.isEmpty()) {

                if (request.getAttribute("errorMsg") == null
                        && request.getAttribute("successMsg") == null) {

                    request.setAttribute(
                        "errorMsg",
                        "Record not found"
                    );
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new ServletException(
                "Unable to load marksheet records", e
            );
        }

        RequestDispatcher rd =
                request.getRequestDispatcher("/MarksheetList.jsp");

        rd.forward(request, response);
    }
}