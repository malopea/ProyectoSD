package Servidor;

import java.util.ArrayList;

public class pregunta {
	public dificultad dif;
	public String enunciado;
	public ArrayList<String> opc;
	
	public pregunta(dificultad a, String b, ArrayList<String> c) {
		this.dif=a;
		this.enunciado=b;
		this.opc=c;
	}
	
	public String getEnunciado() {
		return this.enunciado;
	}
	
	public ArrayList<String> getOpciones() {
		return this.opc;
	}
	
	public int getNumOpc(){ //el numero de opciones va asociado a la dificultad, pero igual es mas sencillo e ineficiente un this.opc.size
		return 0; 
		
	}
	
	
	
	

}
