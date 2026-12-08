package Servidor;

public enum rangoAfinidad {
	NEMESIS,
	ENEMIGO,
	DESCONOCIDO,
	PARIENTE_LEJANO,
	EXCOMPANERO_DE_CLASE,
	COWORKER,
	AMIGO_ONLINE,
	AMIGO,
	AMIGO_CERCANO,
	BFF,
	ALMA_GEMELA,
	LA_MISMA_PERSONA;

	public String getNombre() {
		switch (this) {
			case NEMESIS:
				return "Nemesis";
			case ENEMIGO:
				return "Enemigo";
			case DESCONOCIDO:
				return "Desconocido";
			case PARIENTE_LEJANO:
				return "Pariente lejano";
			case EXCOMPANERO_DE_CLASE:
				return "Excompañero de clase";
			case COWORKER:
				return "Coworker";
			case AMIGO_ONLINE:
				return "Amigo online";
			case AMIGO:
				return "Amigo";
			case AMIGO_CERCANO:
				return "Amigo cercano";
			case BFF:
				return "BFF";
			case ALMA_GEMELA:
				return "Alma gemela";
			case LA_MISMA_PERSONA:
				return "La misma persona";
			default:
				return "Desconocido";
		}
	}

	public static rangoAfinidad obtenerRango(int puntos) {
		if (puntos == 0) {
			return NEMESIS;
		} else if (puntos <= 10) {
			return ENEMIGO;
		} else if (puntos <= 20) {
			return DESCONOCIDO;
		} else if (puntos <= 30) {
			return PARIENTE_LEJANO;
		} else if (puntos <= 40) {
			return EXCOMPANERO_DE_CLASE;
		} else if (puntos <= 50) {
			return COWORKER;
		} else if (puntos <= 60) {
			return AMIGO_ONLINE;
		} else if (puntos <= 70) {
			return AMIGO;
		} else if (puntos <= 80) {
			return AMIGO_CERCANO;
		} else if (puntos <= 99) {
			return BFF;
		} else if (puntos == 100) {
			return ALMA_GEMELA;
		} else {
			return LA_MISMA_PERSONA;
		}
	}
}