package Talonario_Consola_Services;

import java.util.LinkedList;
import java.util.List;

import Talonario_Consola_Models.Talonario;

public class TalonarioServiceImpl implements ITalonario_Serives{

	List<Talonario> talonarios = null;
	
	public TalonarioServiceImpl() {
		talonarios= new LinkedList<>();
	}

	public boolean guardar(Talonario talonario) {
		talonarios.add(talonario);
		return true;
	}
	
	public List<Talonario> recuperarTalonarios() {
		return talonarios;
	}

	public Talonario recuperar(Talonario talonario) {
		
		return talonarios.get(0);
	}
	
	public Talonario modificar(Talonario talonario) {
		return null;
	}

	public boolean elimnar(Talonario talonario) {
		return false;
		
	}
}
