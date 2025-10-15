package net.javaguides.registration.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import net.javaguides.registration.dao.EmployeeDao;
import net.javaguides.registration.model.Employee;

@WebServlet("/editEmployee")
public class EditEmployee extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDao employeeDao;

    @Override
    public void init() {
        employeeDao = new EmployeeDao();
    }

    // 🔹 Display employee details for editing
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        if (idParam != null && !idParam.isEmpty()) {
            int id = Integer.parseInt(idParam);
            Employee employee = employeeDao.getEmployeeById(id);

            if (employee != null) {
                request.setAttribute("employee", employee);
                RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/employee-edit.jsp");
                dispatcher.forward(request, response);
            } else {
                response.getWriter().println("<h3>Employee not found.</h3>");
            }
        } else {
            response.getWriter().println("<h3>Invalid employee ID.</h3>");
        }
    }

    // 🔹 Handle update submission
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String role = request.getParameter("role");
        String salary = request.getParameter("salary");
        String department = request.getParameter("department");

        Employee emp = new Employee();
        emp.setId(id);
        emp.setName(name);
        emp.setRole(role);
        emp.setSalary(new java.math.BigDecimal(salary));
        emp.setDepartment(department);

        employeeDao.updateEmployee(emp);

        // ✅ Redirect back to list page
        response.sendRedirect(request.getContextPath() + "/viewAllEmployee");
    
    }
}

