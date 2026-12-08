package Servidor;

public enum dificultad {
	FACIL, INTERMEDIA, DIFICIL, EXTRA;
	
	public int getPuntos() {
		switch (this) {
			case FACIL:
				return 15;
			case INTERMEDIA:
				return 20;
			case DIFICIL:
				return 30;
			case EXTRA:
				return 900;
			default:
				return 0;
		}
	}
	
	public int getNumOpciones() {
		switch (this) {
			case FACIL:
				return 2;
			case INTERMEDIA:
				return 3;
			case DIFICIL:
				return 4;
			case EXTRA:
				return 5;
			default:
				return 0;
		}
	}

}
