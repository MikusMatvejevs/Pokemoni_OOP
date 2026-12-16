package matvejevs;

public abstract class Pokemons {
	// Atribūti
	private String vards, treneris;
	private int limenis, dziviba, maxDziviba, speks, attelaNumurs, uzvaras;
	private boolean izvairas, paralizets;

	// Konstruktors
	public Pokemons(String vards, String treneris, int limenis, int dziviba, int speks) {
		this.vards = vards;
		this.treneris = treneris;
		this.limenis = limenis;
		this.dziviba = dziviba;
		this.maxDziviba = dziviba;
		this.speks = speks;
		attelaNumurs = (int)(Math.random() * 2) + 1;
		izvairas = false;
		paralizets = false;
		uzvaras = 0;
	}

	// Pievieno uzvaru
	public void pievienotUzvaru() {
	    uzvaras++;
	}

	// Atgriez uzvaru skaitu
	public int getUzvaras() {
	    return uzvaras;
	}

	// Nosaka nepieciesamo uzvaru skaitu
	public int vajadziguUzvaruSkaits() {
	    if (limenis >= 10)
	        return 0;

	    int skaits = 1;

	    for (int i = 1; i < limenis; i++) {
	        skaits *= 2;
	    }

	    return skaits;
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

	public int getMaxDziviba() {
		return maxDziviba;
	}

	public int getAttelaNumurs() {
	    return attelaNumurs;
	}

	public boolean irDzivs() {
		return dziviba > 0;
	}

	// Metodes
	public void izvairities() {
		izvairas = true;
	}

	public void paralizet() {
		paralizets = true;
	}

	public boolean irParalizets() {
	    return paralizets;
	}

	public boolean izlaistGajienu() {
		if (paralizets) {
			paralizets = false;
			return true;
		}
		return false;
	}

	public boolean sanemtBojajumus(int bojajumi) {
	    if (izvairas) {
	        izvairas = false;

	        if (Math.random() < 0.7) {
	            return true;
	        }
	    }

	    dziviba -= bojajumi;
	    if (dziviba < 0)
	        dziviba = 0;

	    return false;
	}

	public void dziedet() {
		dziviba += 20;
		if (dziviba > maxDziviba)
			dziviba = maxDziviba;
	}

	// Dzivibas atjaunosana
	public void dziedet(int daudzums) {
	    dziviba += daudzums;

	    if (dziviba > maxDziviba)
	        dziviba = maxDziviba;
	}

	public boolean attistities() {
	    int vajadzigasUzvaras = vajadziguUzvaruSkaits();

	    if (vajadzigasUzvaras == 0 || uzvaras < vajadzigasUzvaras)
	        return false;

	    uzvaras -= vajadzigasUzvaras;

	    limenis++;
	    speks += 2;
	    maxDziviba += 5;
	    dziviba = maxDziviba;

	    return true;
	}

	public String apskatitAtributus() {
		return "Vārds: " + vards +
				"\nTips: " + noteiktTipu() +
				"\nTreneris: " + treneris +
				"\nLīmenis: " + limenis +
				"\nDzīvība: " + dziviba + "/" + maxDziviba +
				"\nUzbrukuma spēks: " + speks +
				"\nStatuss: " + (paralizets ? "Paralizēts" : "Normāls") +
				"\nUzvaras: " + uzvaras + "/" +
				(vajadziguUzvaruSkaits() == 0 ? "Maksimālais līmenis" : vajadziguUzvaruSkaits());
	}

	// Parbauda vai Pokemons ir izvairījies
	public boolean irIzvairas() {
	    return izvairas;
	}

	// Saglabato datu atjaunosana
	public void atjaunotSaglabatosDatus(int limenis, int dziviba,
	        int maxDziviba, int speks, int attelaNumurs,
	        boolean izvairas, boolean paralizets, int uzvaras) {

	    this.limenis = limenis;
	    this.dziviba = dziviba;
	    this.maxDziviba = maxDziviba;
	    this.speks = speks;
	    this.attelaNumurs = attelaNumurs;
	    this.izvairas = izvairas;
	    this.paralizets = paralizets;
	    this.uzvaras = uzvaras;
	}
}