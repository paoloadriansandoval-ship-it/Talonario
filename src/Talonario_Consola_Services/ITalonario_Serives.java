package Talonario_Consola_Services;

import java.util.List;

import Talonario_Consola_Models.Talonario;

public interface ITalonario_Serives {
	public boolean guardar(Talonario talonario);
	public Talonario recuperar(Talonario talonario);
	public List<Talonario> recuperarTalonarios();
	public Talonario modificar(Talonario talonario);
	public boolean elimnar(Talonario talonario);
	
}
