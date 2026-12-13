package matvejevs;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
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

			if (izvele == -1)
				return;

			if (!p.irDzivs() && izvele != 4) {
				JOptionPane.showMessageDialog(null, "Šis Pokémon vairs nevar cīnīties!");
				return;
			}
			
			if (izvele != 4 && p.izlaistGajienu()) {
				JOptionPane.showMessageDialog(null, p.getVards() + " ir paralizēts un izlaiž gājienu!");
				return;
			}

			switch (izvele) {
			case 0:
				Pokemons pretinieks = izveletiesPokemonu("Izvēlies pretinieku:");
				if (pretinieks == null)
					return;

				if (p == pretinieks) {
					JOptionPane.showMessageDialog(null, "Pokémon nevar uzbrukt pats sev!");
					return;
				}

				if (!pretinieks.irDzivs()) {
					JOptionPane.showMessageDialog(null, "Pretinieks jau ir uzvarēts!");
					return;
				}

				int bojajumi = p.uzbrukt();
				boolean izvairijas = pretinieks.sanemtBojajumus(bojajumi);

				String rezultats;

				if (izvairijas)
					rezultats = pretinieks.getVards() + " izvairījās no uzbrukuma!";
				else
					rezultats = p.getVards() + " uzbruka " + pretinieks.getVards() +
							"!\nBojājumi: " + bojajumi;
				
				if (!izvairijas && pretinieks.irDzivs() && p instanceof ElektriskaisP) {
					if (((ElektriskaisP)p).paralizetPretinieku()) {
						pretinieks.paralizet();
						rezultats += "\n" + pretinieks.getVards() + " tika paralizēts!";
					}
				}

				if (!pretinieks.irDzivs())
					rezultats += "\n\n" + pretinieks.getVards() + " ir uzvarēts!";

				JOptionPane.showMessageDialog(null, rezultats + "\n\n" +
						pretinieks.apskatitAtributus());
				break;

			case 1:
				p.izvairities();
				JOptionPane.showMessageDialog(null, p.getVards() + " ir gatavs izvairīties!");
				break;

			case 2:
				if (p.getDziviba() == p.getMaxDziviba()) {
					JOptionPane.showMessageDialog(null, "Šim Pokémon jau ir maksimāla dzīvība!");
				} else {
					p.dziedet();
					JOptionPane.showMessageDialog(null, p.getVards() + " ir izveseļojies!\n" +
							p.apskatitAtributus());
				}
				break;
			case 3:
				int vecaisLimenis = p.getLimenis();
				p.attistities();

				if (p.getLimenis() == vecaisLimenis)
					JOptionPane.showMessageDialog(null, "Pokémons jau sasniedzis maksimālo līmeni!");
				else
					JOptionPane.showMessageDialog(null, p.getVards() + " attīstījās!\n" +
							p.apskatitAtributus());
				break;

			case 4:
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

			Pokemons p1 = izveletiesPokemonu("Izvēlies pirmo Pokémonu:");
			if (p1 == null)
				return;

			Pokemons p2 = izveletiesPokemonu("Izvēlies otro Pokémonu:");
			if (p2 == null)
				return;

			if (p1 == p2) {
				JOptionPane.showMessageDialog(null, "Jāizvēlas divi dažādi Pokémoni!");
				return;
			}

			if (!p1.irDzivs() || !p2.irDzivs()) {
				JOptionPane.showMessageDialog(null, "Turnīrā nevar piedalīties uzvarēts Pokémons!");
				return;
			}

			String gaita = "";
			int gajiens = 1;

			while (p1.irDzivs() && p2.irDzivs() && gajiens <= 30) {
				gaita += "\n========== GĀJIENS " + gajiens + " ==========\n";
				
				// Pirma Pokemona uzbrukums
				if (p1.izlaistGajienu()) {
					gaita += p1.getVards() + " ir paralizēts un izlaiž gājienu!\n";
				}else {
					int bojajumi = p1.uzbrukt();
					boolean izvairijas = p2.sanemtBojajumus(bojajumi);
					
					if (izvairijas) {
						gaita += p2.getVards() + " izvairījās no uzbrukuma!\n";
					} else {
						gaita += p1.getVards() + " uzbruka " + p2.getVards() +
								" (" + bojajumi + " bojājumi).\n";

						if (p2.irDzivs() && p1 instanceof ElektriskaisP) {
							if (((ElektriskaisP)p1).paralizetPretinieku()) {
								p2.paralizet();
								gaita += p2.getVards() + " tika paralizēts!\n";
							}
						}
					}
				}

				if (p2.irDzivs()) {
					
					if (p2.izlaistGajienu()) {
						gaita += p2.getVards() + " ir paralizēts un izlaiž gājienu!\n";
					}else {
					int bojajumi = p2.uzbrukt();
					boolean izvairijas = p1.sanemtBojajumus(bojajumi);
					
					if (izvairijas) {
						gaita += p1.getVards() + " izvairījās no uzbrukuma!\n";
					} else {
						gaita += p2.getVards() + " uzbruka " + p1.getVards() +
								" (" + bojajumi + " bojājumi).\n";

						if (p1.irDzivs() && p2 instanceof ElektriskaisP) {
							if (((ElektriskaisP)p2).paralizetPretinieku()) {
								p1.paralizet();
								gaita += p1.getVards() + " tika paralizēts!\n";
							}
						}
					}
				}
						
				gaita += p1.getVards() + " HP: " + p1.getDziviba() + " | " 
						+ p2.getVards() + " HP: " + p2.getDziviba() + "\n";
				gajiens++;
				}
				
			
			}
			
			String rezultats;
			
			if (!p1.irDzivs())
				rezultats = "Uzvarēja " + p2.getVards() + "!";
			else if (!p2.irDzivs())
				rezultats = "Uzvarēja " + p1.getVards() + "!";
			else if (p1.getDziviba() > p2.getDziviba())
				rezultats = "Pēc 30 gājieniem uzvarēja " + p1.getVards() + "!";
			else if (p2.getDziviba() > p1.getDziviba())
				rezultats = "Pēc 30 gājieniem uzvarēja " + p2.getVards() + "!";
			else
				rezultats = "Turnīrs beidzās neizšķirti!";


			gaita += "\n========== TURNĪRA REZULTĀTS ==========\n";
			gaita += rezultats + "\n\n";
			gaita += p1.getVards() + " dzīvība: " + p1.getDziviba() + "\n";
			gaita += p2.getVards() + " dzīvība: " + p2.getDziviba();

			JTextArea laukums = new JTextArea(gaita, 18, 45);
			laukums.setEditable(false);
			laukums.setLineWrap(true);
			laukums.setWrapStyleWord(true);

			JScrollPane ritjosla = new JScrollPane(laukums);

			JOptionPane.showMessageDialog(null, ritjosla, "Pokémonu turnīrs",
					JOptionPane.INFORMATION_MESSAGE);
}
}