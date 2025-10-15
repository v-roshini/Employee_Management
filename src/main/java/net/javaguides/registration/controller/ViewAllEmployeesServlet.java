package net.javaguides.registration.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import net.javaguides.registration.dao.EmployeeDao;
import net.javaguides.registration.model.Employee;

@WebServlet("/viewAllEmployees")
public class ViewAllEmployeesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDao employeeDao;

    @Override
    public void init() {
        employeeDao = new EmployeeDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Employee> employees = employeeDao.getAllEmployees();
        request.setAttribute("list", employees);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/view-all-employees.jsp");
        dispatcher.forward(request, response);
    }
}
