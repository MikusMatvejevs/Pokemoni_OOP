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
}