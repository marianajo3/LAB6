package daos;
import beans.Jobs;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DaoJobs {

    //Conectamos a la base de datos
    private final String url = "jdbc:mysql://localhost:3306/hr";
    private final String user = "root";
    private final String pass = "root";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }


    public List<Jobs> listar() {
        List<Jobs> lista = new ArrayList<>();
        String sql = "SELECT job_id, job_title, min_salary, max_salary FROM jobs";
        try (Connection cn = getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Jobs j = new Jobs();
                j.setJobId(rs.getString("job_id"));
                j.setJobTitle(rs.getString("job_title"));
                j.setMinSalary(rs.getInt("min_salary"));
                j.setMaxSalary(rs.getInt("max_salary"));
                lista.add(j);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    // 🔹 2) Añadir un nuevo puesto de trabajo
    public boolean registrar(Jobs job) {
        String sql = "INSERT INTO jobs (job_id, job_title, min_salary, max_salary) VALUES (?,?,?,?)";
        try (Connection cn = getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, job.getJobId());
            ps.setString(2, job.getJobTitle());
            ps.setInt(3, job.getMinSalary());
            ps.setInt(4, job.getMaxSalary());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // 🔹 3) Obtener un puesto por ID
    public Jobs obtenerPorId(String id) {
        String sql = "SELECT job_id, job_title, min_salary, max_salary FROM jobs WHERE job_id=?";
        try (Connection cn = getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Jobs j = new Jobs();
                    j.setJobId(rs.getString("job_id"));
                    j.setJobTitle(rs.getString("job_title"));
                    j.setMinSalary(rs.getInt("min_salary"));
                    j.setMaxSalary(rs.getInt("max_salary"));
                    return j;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}

