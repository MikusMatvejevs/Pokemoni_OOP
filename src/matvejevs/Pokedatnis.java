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
		
		// Divu Pokemonu turnirs
		private static void turnirs() {
			if (pokemoni.size() < 2) {
				JOptionPane.showMessageDialog(null, "Turnīram nepieciešami vismaz divi Pokémoni!");
				return;
			}

			Pokemons speletajs = izveletiesPokemonu("Izvēlies savu Pokémonu:");
			if (speletajs == null)
				return;

			Pokemons dators = izveletiesPokemonu("Izvēlies otro Pokémonu:");
			if (dators == null)
				return;

			if (speletajs == dators) {
				JOptionPane.showMessageDialog(null, "Jāizvēlas divi dažādi Pokémoni!");
				return;
			}

			if (!speletajs.irDzivs() || !dators.irDzivs()) {
				JOptionPane.showMessageDialog(null, "Turnīrā nevar piedalīties uzvarēts Pokémons!");
				return;
			}

			int gajiens = 1;
			boolean padevas = false;

			while (speletajs.irDzivs() && dators.irDzivs() && gajiens <= 30) {
				
				String gaita = "\n========== GĀJIENS " + gajiens + " ==========\n";
				
				// Speletaja gajiens
				if (speletajs.izlaistGajienu()) {
					gaita += speletajs.getVards() + " ir paralizēts un izlaiž gājienu!\n";
				}else {
					String[] darbibas = { "Uzbrukt", "Izvairīties", "Padoties" };

					String informacija = "Tavs Pokémon: " + speletajs.getVards()
							+ "\nDzīvība: " + speletajs.getDziviba() + "/" + speletajs.getMaxDziviba()
							+ "\n\nPretinieks: " + dators.getVards()
							+ "\nDzīvība: " + dators.getDziviba() + "/" + dators.getMaxDziviba()
							+ "\n\nIzvēlies savu gājienu:";

					int izvele = JOptionPane.showOptionDialog(null, informacija,
							"Tavs gājiens", JOptionPane.DEFAULT_OPTION,
							JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]);

					if (izvele == -1)
						return;

					if (izvele == 2) {
						padevas = true;
						break;
					}

					if (izvele == 0) {
						gaita += veiktUzbrukumu(speletajs, dators);
					} else {
						speletajs.izvairities();
						gaita += speletajs.getVards() + " gatavojas izvairīties!\n";
					}
				}

				// Datora gajiens
				if (dators.irDzivs()) {

					if (dators.izlaistGajienu()) {
						gaita += dators.getVards() + " ir paralizēts un izlaiž gājienu!\n";
					} else {
						int datoraIzvele = izveletiesDatoraGajienu(dators);

						if (datoraIzvele == 0) {
							gaita += veiktUzbrukumu(dators, speletajs);
						} else {
							dators.izvairities();
							gaita += dators.getVards() + " gatavojas izvairīties!\n";
						}
					}
				}

				gaita += "\n" + speletajs.getVards() + " HP: " + speletajs.getDziviba()
						+ " | " + dators.getVards() + " HP: " + dators.getDziviba();

				JOptionPane.showMessageDialog(null, gaita, "Pokémonu turnīrs",
						JOptionPane.INFORMATION_MESSAGE);

				gajiens++;
			}

			// Turnira rezultats
			String rezultats;

			if (padevas)
				rezultats = "Tu padevies! Uzvarēja " + dators.getVards() + "!";
			else if (!speletajs.irDzivs())
				rezultats = "Uzvarēja " + dators.getVards() + "!";
			else if (!dators.irDzivs())
				rezultats = "Uzvarēja " + speletajs.getVards() + "!";
			else if (speletajs.getDziviba() > dators.getDziviba())
				rezultats = "Pēc 30 gājieniem uzvarēja " + speletajs.getVards() + "!";
			else if (dators.getDziviba() > speletajs.getDziviba())
				rezultats = "Pēc 30 gājieniem uzvarēja " + dators.getVards() + "!";
			else
				rezultats = "Turnīrs beidzās neizšķirti!";

			JOptionPane.showMessageDialog(null,
					rezultats + "\n\n" +
					speletajs.getVards() + " HP: " + speletajs.getDziviba() + "\n" +
					dators.getVards() + " HP: " + dators.getDziviba(),
					"Turnīra rezultāts", JOptionPane.INFORMATION_MESSAGE);
		}

		// Datora gajiena izvele
		private static int izveletiesDatoraGajienu(Pokemons dators) {

			// Ja dziviba ir maza, dators biežak izvairas
			if (dators.getDziviba() <= dators.getMaxDziviba() / 3) {
				if (Math.random() < 0.6)
					return 1;
			}

			// 20% iespeja izvairities
			if (Math.random() < 0.2)
				return 1;

			// Citadi uzbrukt
			return 0;
		}

		// Uzbrukuma izpilde
		private static String veiktUzbrukumu(Pokemons uzbrucejs, Pokemons aizsargs) {

			int bojajumi = uzbrucejs.uzbrukt();
			boolean izvairijas = aizsargs.sanemtBojajumus(bojajumi);

			if (izvairijas) {
				return aizsargs.getVards() + " izvairījās no uzbrukuma!\n";
			}

			String pazinojums = uzbrucejs.getVards() + " uzbruka "
					+ aizsargs.getVards() + "! Bojājumi: " + bojajumi + "\n";

			// Elektriskajam Pokemonam ir iespeja paralizet pretinieku
			if (aizsargs.irDzivs() && uzbrucejs instanceof ElektriskaisP) {
				if (((ElektriskaisP) uzbrucejs).paralizetPretinieku()) {
					aizsargs.paralizet();
					pazinojums += aizsargs.getVards() + " tika paralizēts!\n";
				}
			}

			if (!aizsargs.irDzivs()) {
				pazinojums += aizsargs.getVards() + " ir uzvarēts!\n";
			}

			return pazinojums;
		}

}