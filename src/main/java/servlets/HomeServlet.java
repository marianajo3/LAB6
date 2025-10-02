package servlets;

import beans.employees;
import daos.DaoEmployee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/")
public class HomeServlet extends HttpServlet {

    private DaoEmployee dao = new DaoEmployee();



    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<employees> empleados = dao.listar();
        req.setAttribute("empleados", empleados);
        req.getRequestDispatcher("/WEB-INF/home.jsp").forward(req, resp);



    }
}
