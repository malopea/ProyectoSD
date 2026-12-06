package Servidor;

public class sala {
	public String cod; //codigo de referencia a la sala, que permite unirse a otro jugador(no se si hacerlo random o poder elegir)
	public cliNHilo P1;//El jugador sera el hilo, al final es el jugador dentro del paquete servidor
	public cliNHilo P2;//Una sala como maximo esta formada por 2 jugadores
	
	public sala(String a, cliNHilo b) {
		this.cod=a;
		this.P1=b;
		this.P2=null; //Como es un jugador el que crea la sala, al crearse solo hay 1
		//asignandole null permite saber cuando esta llena o vaciaa
	}
	
	public boolean anadirP2(cliNHilo a) {
		if(this.estaLlena()) {
			return false;
		}
		this.P2=a;
		return true;
	}
	
	public  boolean estaLlena() {
		return !(this.P2==null);//si p2 null, devuelve false (vacia)
	}
	
	public cliNHilo getP1() {
		return this.P1;
	}
	public cliNHilo getP2() {
		return this.P2;
	}
	
	public String getCod() {
		return this.cod;
	}
	
	public boolean codCorrecto(String a) {
		return this.cod==a;
	}

}
