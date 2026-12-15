package matvejevs;

public class UdensP extends Pokemons {

	// Konstruktors
	public UdensP(String vards, String treneris, int limenis) {
		super(vards, treneris, limenis, 120, 13);
	}

	// Metodes
	@Override
	public int uzbrukt() {
		return getSpeks() + getLimenis() * 2 + 3;
	}

	@Override
	public String noteiktTipu() {
		return "Ūdens";
	}
	
	// Ipasa speja atjaunoties
	public boolean atjaunoties() {
	    return Math.random() < 0.30;
	}
}