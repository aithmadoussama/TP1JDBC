package dao;

import com.mysql.cj.xdevapi.PreparableStatement;
import entities.Employe;
import java.sql.Connection;
import java.util.List;
import util.Connexion;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class EmployeDao implements Idao<Employe> {

    @Override
    public Employe findById(int id) throws Exception {
        String sql = "SELECT * FROM employe WHERE id=?";
        try (PreparedStatement ps = Connexion.getInstance().getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Employe(rs.getInt("id"), rs.getString("nom"), rs.getString("poste"));
                }
                return null;
            }
        }
    }

    @Override
    public List<Employe> findAll() throws Exception {
        String sql = "SELECT * FROM employe";
        List<Employe> list = new ArrayList<>();
        try (Statement st = Connexion.getInstance().getConnection().createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Employe(rs.getInt("id"), rs.getString("nom"), rs.getString("poste")));
            }
        }
        return list;
    }

    @Override
    public int insert(Employe e) throws Exception {
        String sql = "INSERT INTO employe(nom,poste) VALUES(?,?)";
        try (PreparedStatement ps = Connexion.getInstance().getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getNom());
            ps.setString(2, e.getPoste());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    e.setId(keys.getInt(1));
                    return e.getId();
                }
            }
            return -1;
        }
    }

    @Override
    public boolean update(Employe e) throws Exception {
        String sql = "UPDATE employe SET nom=?, poste=? WHERE id=?";
        try (PreparedStatement ps = Connexion.getInstance().getConnection().prepareStatement(sql)) {
            ps.setString(1, e.getNom());
            ps.setString(2, e.getPoste());
            ps.setInt(3, e.getId());
            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM employe WHERE id=?";
        try (PreparedStatement ps = Connexion.getInstance().getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
}
