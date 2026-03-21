package Talonario_Consola_Services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import Talonario_Consola.Conexión.ConexiónMySQL;
import Talonario_Consola_Models.Talonario;

public class TalonarioServiceImpl implements ITalonario_Serives{

	List<Talonario> talonarios = null;
	
	public TalonarioServiceImpl() {
		talonarios= new LinkedList<>();
	}

	public boolean guardar(Talonario talonario) {
		boolean hecho = false;
		ConexiónMySQL conexión = new ConexiónMySQL();
		Connection con = null;
		PreparedStatement ps;
		String slq = "INSERT INTO talonario(carnet, descripcion, fecha, estado) values(?,?,?,?)";
		try{
			con = conexión.getConexion();
			ps = con.prepareStatement(slq);
			ps.setString(1, talonario.getCarnet());
			ps.setString(2, talonario.getDescripcion());
			ps.setString(3, talonario.getFecha());
			ps.setString(4, talonario.getEstado());
			ps.execute();
			hecho = true;
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			try {
				con.close();
			} catch (SQLException e) {
			e.printStackTrace();
			}
		}
		return hecho;
	}
	
	public List<Talonario> recuperarTalonarios() {
		return talonarios;
	}

	public Talonario recuperar(Talonario talonario) {
		return talonarios.get(0);
	}
	
	public boolean modificar(Talonario talonario) {
		boolean hecho = false;
		ConexiónMySQL conexión = new ConexiónMySQL();
		Connection con = null;
		PreparedStatement ps;
		String slq = "UPDATE talonario set descripcion=?, fecha=?, estado=? WHERE carnet=?";
		try{
			con = conexión.getConexion();
			ps = con.prepareStatement(slq);
			ps.setString(1, talonario.getDescripcion());
			ps.setString(2, talonario.getFecha());
			ps.setString(3, talonario.getEstado());
			ps.setString(4, talonario.getCarnet());
			ps.executeUpdate();
			hecho = true;
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			try {
				con.close();
			} catch (SQLException e) {
			e.printStackTrace();
			}
		}
		return hecho;
	}

	public boolean elimnar(Talonario talonario) {
		return false;
		
	}
}
