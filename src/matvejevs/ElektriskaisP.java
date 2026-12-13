package matvejevs;

public class ElektriskaisP extends Pokemons {
	
	public ElektriskaisP(String vards, String treneris, int limenis) {
		super(vards, treneris, limenis, 100, 15);
	}

	// Metodes
	@Override
	public int uzbrukt() {
		return getSpeks() + getLimenis() * 2 + (int)(Math.random() * 6);
	}

	@Override
	public String noteiktTipu() {
		return "Elektriskais";
	}
	
	public boolean paralizetPretinieku() {
		return Math.random() < 0.30;
	}
}