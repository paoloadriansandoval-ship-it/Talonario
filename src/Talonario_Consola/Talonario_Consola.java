package Talonario_Consola;

import Talonario_Consola_Models.Talonario;

public class Talonario_Consola{
	public static void main(String[] args) {
		modificar();	
	}
	public static void guardar() {
		Talonario talonario = new Talonario();
		talonario.setId(1);
		talonario.setCarnet("SA100624");
		talonario.setDescripcion("Matricula Cuota 1");
		talonario.setFecha("21-03-26");
		talonario.setEstado("A");
		
		boolean r = talonario.guardar(talonario);
		
		if (r)
			System.out.println("Guardado Exitoso");
		else
			System.out.println("Error al guardar");
		}
	public static void modificar() {
		Talonario talonario = new Talonario();
		talonario.setCarnet("SA100624");
		talonario.setDescripcion("Matricula Cuota 2");
		talonario.setFecha("22-03-27");
		talonario.setEstado("B");
		
		boolean r = talonario.modificar(talonario);
		
		if (r)
			System.out.println("Modificación Exitosa");
		else
			System.out.println("Error al modificar");
		}
}
