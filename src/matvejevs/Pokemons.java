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
}