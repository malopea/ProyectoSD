package Servidor;

public enum dificultad {
	FACIL, INTERMEDIA, DIFICIL, EXTRA;
	
	public int getPuntos() {
		switch (this) {
			case FACIL:
				return 1;
			case INTERMEDIA:
				return 2;
			case DIFICIL:
				return 3;
			case EXTRA:
				return 5;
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
