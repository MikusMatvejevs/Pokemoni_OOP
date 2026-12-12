package matvejevs;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Pokedatnis {
	private static ArrayList<Pokemons> pokemoni = new ArrayList<Pokemons>();

	public static void main(String[] args) {
		sakums();
	}

	// Galvena izvelne
	public static void sakums() {
		while (true) {
			String[] izveles = { "Izveidot Pokémonu", "Apskatīt Pokémonus", "Darbības ar Pokémonu",
					"Pokémonu turnīrs", "Iziet" };

			int izvele = JOptionPane.showOptionDialog(null, "Izvēlies darbību:", "Pokémonu datubāze",
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, izveles, izveles[0]);

			if (izvele == -1 || izvele == 4)
				return;

			switch (izvele) {
			case 0:
				izveidotPokemonu();
				break;
			case 1:
				apskatitPokemonus();
				break;
			case 2:
				darbibasArPokemonu();
				break;
			case 3:
				turnirs();
				break;
			}
		}
	}
	
	// Jauna Pokemona izveide
		private static void izveidotPokemonu() {
			String[] tipi = { "Elektriskais", "Ūdens" };
			String tips = (String) JOptionPane.showInputDialog(null, "Izvēlies Pokémonu tipu:", "Jauns Pokémon",
					JOptionPane.QUESTION_MESSAGE, null, tipi, tipi[0]);

			if (tips == null)
				return;

			String vards = JOptionPane.showInputDialog(null, "Ievadi Pokémonu vārdu:");
			if (vards == null || vards.trim().isEmpty()) {
				JOptionPane.showMessageDialog(null, "Vārds nav ievadīts!");
				return;
			}

			String treneris = JOptionPane.showInputDialog(null, "Ievadi trenera vārdu:");
			if (treneris == null || treneris.trim().isEmpty()) {
				JOptionPane.showMessageDialog(null, "Trenera vārds nav ievadīts!");
				return;
			}

			if (tips.equals("Elektriskais"))
				pokemoni.add(new ElektriskaisP(vards.trim(), treneris.trim(), 1));
			else
				pokemoni.add(new UdensP(vards.trim(), treneris.trim(), 1));

			JOptionPane.showMessageDialog(null, "Pokémon " + vards + " tika izveidots!");
		}
		
		// Visu Pokemonu apskate
		private static void apskatitPokemonus() {
			if (pokemoni.size() == 0) {
				JOptionPane.showMessageDialog(null, "Nav izveidots neviens Pokémon!");
				return;
			}

			String teksts = "";
			for (int i = 0; i < pokemoni.size(); i++) {
				teksts += (i + 1) + ". " + pokemoni.get(i).apskatitAtributus() + "\n\n";
			}

			JOptionPane.showMessageDialog(null, teksts, "Pokémonu saraksts", JOptionPane.INFORMATION_MESSAGE);
		}
		
		// Izveleta Pokemona sanemsana
		private static Pokemons izveletiesPokemonu(String pazinojums) {
			if (pokemoni.size() == 0) {
				JOptionPane.showMessageDialog(null, "Vispirms izveido Pokémonu!");
				return null;
			}

			String[] izveles = new String[pokemoni.size()];
			for (int i = 0; i < pokemoni.size(); i++) {
				izveles[i] = (i + 1) + ". " + pokemoni.get(i).getVards() + " (" + pokemoni.get(i).noteiktTipu() + ")";
			}

			String izvele = (String) JOptionPane.showInputDialog(null, pazinojums, "Pokémonu izvēle",
					JOptionPane.QUESTION_MESSAGE, null, izveles, izveles[0]);

			if (izvele == null)
				return null;

			for (int i = 0; i < izveles.length; i++) {
				if (izveles[i].equals(izvele))
					return pokemoni.get(i);
			}

			return null;
		}
		
		// Darbibas ar izveleto Pokemonu
		private static void darbibasArPokemonu() {
			Pokemons p = izveletiesPokemonu("Izvēlies Pokémonu:");
			if (p == null)
				return;

			String[] darbibas = { "Uzbrukt", "Izvairīties", "Dziedēt", "Attīstīties", "Apskatīt atribūtus" };
			int izvele = JOptionPane.showOptionDialog(null, "Ko darīt ar " + p.getVards() + "?", "Pokémonu darbības",
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]);

			switch (izvele) {
			case 0:
				JOptionPane.showMessageDialog(null, p.getVards() + " uzbrukuma spēks: " + p.uzbrukt());
				break;
			case 1:
				p.izvairities();
				JOptionPane.showMessageDialog(null, p.getVards() + " ir gatavs izvairīties no nākamā uzbrukuma!");
				break;
			case 2:
				p.dziedet();
				JOptionPane.showMessageDialog(null, p.getVards() + " ir izveseļojies!\n" + p.apskatitAtributus());
				break;
			case 3:
				p.attistities();
				JOptionPane.showMessageDialog(null, p.getVards() + " attīstījās!\n" + p.apskatitAtributus());
				break;
			case 4:
				JOptionPane.showMessageDialog(null, p.apskatitAtributus());
				break;
			}
		}
}