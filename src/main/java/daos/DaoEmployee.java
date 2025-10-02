package daos;

import beans.employees;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DaoEmployee {

    private final String url = "jdbc:mysql://localhost:3306/hr";
    private final String user = "root";
    private final String pass = "root";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }

    // Use este metodo para separar el nombre del apellido
    private String[] splitName(String full) {
        String[] parts = full.trim().split(" ", 2);
        String first = parts.length > 0 ? parts[0] : "";
        String last  = parts.length > 1 ? parts[1] : "";
        return new String[]{first, last};
    }

    //listado
    public List<employees> listar() {
        List<employees> lista = new ArrayList<>();
        String sql = "SELECT employee_id, first_name, last_name, email, job_id, salary FROM employees ORDER BY employee_id";
        try (Connection cn = getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                employees e = new employees();
                e.setEmployeeId(rs.getInt("employee_id"));
                String full = rs.getString("first_name") + " " + rs.getString("last_name");
                e.setFullNameEmployee(full.trim());
                e.setEmail(rs.getString("email"));
                e.setHireDate(rs.getDate("hire_date"));
                e.setJobId(rs.getString("job_id"));
                e.setSalary(rs.getBigDecimal("salary"));
                e.setDepartmentId(rs.getInt("department_id"));
                lista.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    // obtener por id
    public employees obtenerPorId(int id) {
        String sql = "SELECT employee_id, first_name, last_name, email, hire_date, job_id, salary, department_id FROM employees WHERE employee_id=?";
        try (Connection cn = getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    employees e = new employees();
                    e.setEmployeeId(rs.getInt("employee_id"));
                    String full = rs.getString("first_name") + " " + rs.getString("last_name");
                    e.setFullNameEmployee(full.trim());
                    e.setEmail(rs.getString("email"));
                    e.setHireDate(rs.getDate("hire_date"));
                    e.setJobId(rs.getString("job_id"));
                    e.setSalary(rs.getBigDecimal("salary"));
                    e.setDepartmentId(rs.getInt("department_id"));
                    return e;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    //registro
    public boolean registrar(employees emp) {
        String sql = "INSERT INTO employees (first_name, last_name, email, hire_date, job_id, salary, department_id) VALUES (?,?,?,?,?,?,?)";
        String[] names = splitName(emp.getFullNameEmployee());
        try (Connection cn = getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, names[0]);
            ps.setString(2, names[1]);
            ps.setString(3, emp.getEmail());
            ps.setDate(4, new java.sql.Date(emp.getHireDate().getTime()));
            ps.setString(5, emp.getJobId());
            ps.setBigDecimal(6, emp.getSalary());
            ps.setInt(7, emp.getDepartmentId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    //editado
    public boolean actualizar(int id, employees emp) {
        String sql = "UPDATE employees SET first_name=?, last_name=?, email=?, hire_date=?, job_id=?, salary=?, department_id=? WHERE employee_id=?";
        String[] names = splitName(emp.getFullNameEmployee());
        try (Connection cn = getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, names[0]);
            ps.setString(2, names[1]);
            ps.setString(3, emp.getEmail());
            ps.setDate(4, new java.sql.Date(emp.getHireDate().getTime()));
            ps.setString(5, emp.getJobId());
            ps.setBigDecimal(6, emp.getSalary());
            ps.setInt(7, emp.getDepartmentId());
            ps.setInt(8, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    //borrado
    public boolean eliminar(int id) {
        String sql = "DELETE FROM employees WHERE employee_id=?";
        try (Connection cn = getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}

