package Talonario_Consola;

import Talonario_Consola_Models.Talonario;

public class Talonario_Consola{
	public static void main(String[] args) {
	System.out.println("hola, mundo");
	
	Talonario talonario = new Talonario();
	talonario.setId(1);
	talonario.setCarnet("SA100624");
	talonario.setDescripcion("Matricula Cuota 1");
	talonario.setFecha("21-03-26");
	talonario.setEstado("A");
	
	talonario.guardar(talonario);
	}
}
