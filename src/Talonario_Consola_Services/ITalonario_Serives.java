package Talonario_Consola_Services;

import Talonario_Consola_Models.Talonario;

public interface ITalonario_Serives {
	public boolean guardar(Talonario talonario);
	public Talonario recuperar(Talonario talonario);
	public Talonario modificar(Talonario talonario);
	public boolean elimnar(Talonario talonario);
}
