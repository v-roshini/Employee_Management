package net.javaguides.registration.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import net.javaguides.registration.dao.EmployeeDao;
import net.javaguides.registration.model.Employee;

@WebServlet(urlPatterns = {"/employee", "/viewAllEmployee"})
public class EmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDao dao;

    @Override
    public void init() {
        dao = new EmployeeDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("search"); // 👈 get search text
        List<Employee> list;

        if (keyword != null && !keyword.trim().isEmpty()) {
            list = dao.searchEmployees(keyword);  // new DAO method
        } else {
            list = dao.getAllEmployees();
        }

        request.setAttribute("list", list);
        request.setAttribute("search", keyword);
        request.getRequestDispatcher("/WEB-INF/views/employee-list.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            Employee emp = new Employee();
            emp.setName(request.getParameter("name"));
            emp.setRole(request.getParameter("role"));
            emp.setSalary(new BigDecimal(request.getParameter("salary")));
            emp.setDepartment(request.getParameter("department"));
            dao.insertEmployee(emp);
        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.deleteEmployee(id);
        }

        response.sendRedirect(request.getContextPath() + "/employee");
    }
}
