package matvejevs;

public abstract class Pokemons {
	// Atribūti
	private String vards, treneris;
	private int limenis, dziviba, maxDziviba, speks;
	private boolean izvairas;
	
	// Konstruktors
		public Pokemons(String vards, String treneris, int limenis, int dziviba, int speks) {
			this.vards = vards;
			this.treneris = treneris;
			this.limenis = limenis;
			this.dziviba = dziviba;
			this.maxDziviba = dziviba;
			this.speks = speks;
			izvairas = false;
		}
	
		// Abstraktas metodes
		public abstract int uzbrukt();
		public abstract String noteiktTipu();

		// Get metodes
		public String getVards() {
			return vards;
		}

		public String getTreneris() {
			return treneris;
		}

		public int getLimenis() {
			return limenis;
		}

		public int getDziviba() {
			return dziviba;
		}

		public int getSpeks() {
			return speks;
		}

		public boolean irDzivs() {
			return dziviba > 0;
		}

}