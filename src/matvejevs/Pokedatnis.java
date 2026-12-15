package matvejevs;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class Pokedatnis {
	private static ArrayList<Pokemons> pokemoni = new ArrayList<Pokemons>();

	public static void main(String[] args) {
		sakums();
	}

	// Galvena izvelne
	public static void sakums() {
		while (true) {
			String[] izveles = { "Izveidot Pokémonu", "Apskatīt Pokémonus", "Pokémonu pārvaldība",
					"Pokémonu turnīrs", "Iziet" };

			int izvele = JOptionPane.showOptionDialog(null, "Izvēlies darbību:", "Pokémon",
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
				Turnirs.turnirs(pokemoni);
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

			Pokemons jaunaisPokemons;

			if (tips.equals("Elektriskais"))
			    jaunaisPokemons = new ElektriskaisP(vards.trim(), treneris.trim(), 1);
			else
			    jaunaisPokemons = new UdensP(vards.trim(), treneris.trim(), 1);
			
			pokemoni.add(jaunaisPokemons);
			paraditIzveidotoPokemonu(jaunaisPokemons);
		}
		
		// Izveidota Pokemona attelosana
		private static void paraditIzveidotoPokemonu(Pokemons p) {

		    String tips;

		    if (p.noteiktTipu().equals("Elektriskais"))
		        tips = "elektriskais";
		    else
		        tips = "udens";

		    String nosaukums = tips + p.getAttelaNumurs() + "_idle.png";

		    URL resurss = Pokedatnis.class.getResource("/atteli/" + nosaukums);

		    if (resurss == null) {
		        JOptionPane.showMessageDialog(null,
		                "Pokémon izveidots, bet attēlu neizdevās atrast: " + nosaukums);
		        return;
		    }

		    Image bilde = new ImageIcon(resurss).getImage();
		    bilde = bilde.getScaledInstance(220, 180, Image.SCALE_SMOOTH);

		    JLabel virsraksts = new JLabel("Jūsu Pokémons:", SwingConstants.CENTER);
		    JLabel attels = new JLabel(new ImageIcon(bilde), SwingConstants.CENTER);
		    JLabel vards = new JLabel(p.getVards(), SwingConstants.CENTER);

		    JPanel panelis = new JPanel(new BorderLayout(5, 5));

		    panelis.add(virsraksts, BorderLayout.NORTH);
		    panelis.add(attels, BorderLayout.CENTER);
		    panelis.add(vards, BorderLayout.SOUTH);

		    JOptionPane.showMessageDialog(null, panelis,
		            "Pokémon izveidots!", JOptionPane.INFORMATION_MESSAGE);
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

			String[] darbibas = { "Dziedēt", "Attīstīties", "Apskatīt atribūtus" };
			int izvele = JOptionPane.showOptionDialog(null, "Ko darīt ar " + p.getVards() + "?", "Pokémonu pārvaldība",
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]);

			if (izvele == -1)
				return;

			switch (izvele) {
			case 0:
				if (p.getDziviba() == p.getMaxDziviba()) {
					JOptionPane.showMessageDialog(null, "Šim Pokémon jau ir maksimāla dzīvība!");
				} else {
					p.dziedet();
					JOptionPane.showMessageDialog(null, p.getVards() + " ir izveseļojies!\n" +
							p.apskatitAtributus());
				}
				break;
			case 1:
				int vecaisLimenis = p.getLimenis();
				p.attistities();

				if (p.getLimenis() == vecaisLimenis)
					JOptionPane.showMessageDialog(null, "Pokémons jau sasniedzis maksimālo līmeni!");
				else
					JOptionPane.showMessageDialog(null, p.getVards() + " attīstījās!\n" +
							p.apskatitAtributus());
				break;

			case 2:
				JOptionPane.showMessageDialog(null, p.apskatitAtributus());
				break;
			}
		}

}