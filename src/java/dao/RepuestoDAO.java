package dao;

import java.sql.*;
import java.util.ArrayList;
import modelo.Repuesto;
import util.Conexion;

public class RepuestoDAO {

    public ArrayList<Repuesto> listar() {

        ArrayList<Repuesto> lista = new ArrayList<>();

        String sql = "SELECT * FROM repuestos";

        try {

            Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Repuesto r = new Repuesto();

                r.setId(rs.getInt("id"));
                r.setNombre(rs.getString("nombre"));
                r.setMarca(rs.getString("marca"));
                r.setPrecio(rs.getDouble("precio"));
                r.setImagen(rs.getString("imagen"));

                lista.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public boolean agregar(Repuesto r) {

        String sql = "INSERT INTO repuestos(nombre,marca,precio,imagen) VALUES(?,?,?,?)";

        try {

            Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, r.getNombre());
            ps.setString(2, r.getMarca());
            ps.setDouble(3, r.getPrecio());
            ps.setString(4, r.getImagen());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean eliminar(int id) {

        String sql = "DELETE FROM repuestos WHERE id=?";

        try {

            Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public Repuesto buscar(int id) {

        Repuesto r = new Repuesto();

        String sql = "SELECT * FROM repuestos WHERE id=?";

        try {

            Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                r.setId(rs.getInt("id"));
                r.setNombre(rs.getString("nombre"));
                r.setMarca(rs.getString("marca"));
                r.setPrecio(rs.getDouble("precio"));
                r.setImagen(rs.getString("imagen"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return r;
    }

    public boolean actualizar(Repuesto r) {

        String sql = "UPDATE repuestos SET nombre=?, marca=?, precio=?, imagen=? WHERE id=?";

        try {

            Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, r.getNombre());
            ps.setString(2, r.getMarca());
            ps.setDouble(3, r.getPrecio());
            ps.setString(4, r.getImagen());
            ps.setInt(5, r.getId());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}