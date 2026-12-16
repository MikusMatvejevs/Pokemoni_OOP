package matvejevs;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

public class Pokedatnis {
	private static ArrayList<Pokemons> pokemoni = new ArrayList<Pokemons>();

	public static void main(String[] args) {
		Skana.ieladetSkanas();
	    Skana.saktFonaMuziku();

	    if (Saglabasana.irSaglabajums()) {
	        Saglabasana.ieladet(pokemoni);
	    }

	    sakums();

	    Skana.apturetFonaMuziku();
	}

	// Galvena izvelne
	public static void sakums() {
		while (true) {
			String[] izveles = {
				    "Izveidot Pokémonu",
				    "Apskatīt Pokémonus",
				    "Pokémonu pārvaldība",
				    "Pokémonu turnīrs",
				    "Spēles progress",
				    "Iziet"
				};

			int izvele = JOptionPane.showOptionDialog(null, "Izvēlies darbību:", "Pokémon",
					JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, izveles, izveles[0]);
			
			if (izvele != -1) {
			    Skana.klikskana();
			}

			if (izvele == -1 || izvele == 5)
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
			case 4:
			    parvalditSpelesProgresu();
			    break;
			case 5:
			    if (!Saglabasana.irSaglabajums()) {
			        JOptionPane.showMessageDialog(null,
			                "Nav atrasts saglabājuma fails!");
			        break;
			    }

			    int ieladesana = JOptionPane.showConfirmDialog(null,
			            "Vai vēlies ielādēt saglabājumu?\nEsošais progress tiks aizvietots.",
			            "Ielādēt spēli",
			            JOptionPane.YES_NO_OPTION);

			    if (ieladesana == JOptionPane.YES_OPTION) {
			        Saglabasana.ieladet(pokemoni);
			    }
			    break;

			case 6:
			    int apstiprinajums = JOptionPane.showConfirmDialog(null,
			            "Vai tiešām vēlies sākt no jauna?\nViss progress tiks dzēsts!",
			            "Sākt no jauna",
			            JOptionPane.YES_NO_OPTION,
			            JOptionPane.WARNING_MESSAGE);

			    if (apstiprinajums == JOptionPane.YES_OPTION) {
			        pokemoni.clear();

			        if (Saglabasana.dzestSaglabajumu()) {
			            JOptionPane.showMessageDialog(null,
			                    "Progress veiksmīgi izdzēsts!");
			        } else {
			            JOptionPane.showMessageDialog(null,
			                    "Progress notīrīts, bet saglabājuma failu neizdevās izdzēst!");
			        }
			    }
			    break;
			}
		}
	}
	
	// Jauna Pokemona izveide
		private static void izveidotPokemonu() {
			String[] tipi = { "Elektriskais", "Ūdens" };
			String tips = (String) JOptionPane.showInputDialog(null, "Izvēlies Pokémonu tipu:", "Jauns Pokémon",
					JOptionPane.QUESTION_MESSAGE, null, tipi, tipi[0]);

			if (tips != null)
			    Skana.klikskana();
			
			if (tips == null)
				return;

			String vards = ievaditTikaiBurtus("Ievadi Pokémonu vārdu:");
			if (vards == null)
			    return;

			String treneris = ievaditTikaiBurtus("Ievadi trenera vārdu:");
			if (treneris == null)
			    return;

			Pokemons jaunaisPokemons;

			if (tips.equals("Elektriskais"))
			    jaunaisPokemons = new ElektriskaisP(vards.trim(), treneris.trim(), 1);
			else
			    jaunaisPokemons = new UdensP(vards.trim(), treneris.trim(), 1);
			
			pokemoni.add(jaunaisPokemons);
			Skana.izveidosanasSkana();
			paraditIzveidotoPokemonu(jaunaisPokemons);
		}
		
		// Parbauda vai ievaditi tikai burti
		private static String ievaditTikaiBurtus(String pazinojums) {

		    while (true) {
		        String teksts = JOptionPane.showInputDialog(null, pazinojums);

		        if (teksts == null)
		            return null;

		        teksts = teksts.trim();

		        if (teksts.matches("[\\p{L} ]+"))
		            return teksts;

		        JOptionPane.showMessageDialog(null,
		                "Atļauts ievadīt tikai burtus!");
		    }
		}
		
		// Izveidota Pokemona attelosana
		private static void paraditIzveidotoPokemonu(Pokemons p) {

			ImageIcon pokemonuAttels = PokemonuAtteli.ieladetAttelu(p, "idle");

			if (pokemonuAttels == null) {
				JOptionPane.showMessageDialog(null,
						"Pokémon izveidots, bet attēlu neizdevās ielādēt!");
				return;
			}

			JLabel virsraksts = new JLabel("Jūsu Pokémons:", SwingConstants.CENTER);
			JLabel attels = new JLabel(pokemonuAttels, SwingConstants.CENTER);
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

		    JPanel sarakstaPanelis = new JPanel(new GridLayout(0, 1, 5, 5));

			for (int i = 0; i < pokemoni.size(); i++) {
				  Pokemons p = pokemoni.get(i);

			        // Izvelas Pokemon attela stavokli
			        String stavoklis = "idle";

			        if (!p.irDzivs())
			            stavoklis = "defeated";
			        else if (p.irParalizets())
			            stavoklis = "paralyzed";

			        // Ielade Pokemona attelu
			        ImageIcon attels = PokemonuAtteli.ieladetAttelu(p, stavoklis);

			        JLabel attelaLauks;

			        if (attels == null) {
			            attelaLauks = new JLabel("Attēls nav atrasts");
			        }else {
			        	Image bilde = attels.getImage().getScaledInstance(
			                    65, 65, Image.SCALE_SMOOTH);
			            attelaLauks = new JLabel(new ImageIcon(bilde));
			        }
			        
			        // Pokemona atributi
			        JTextArea atributi = new JTextArea(p.apskatitAtributus(), 7, 25);
			        atributi.setEditable(false);
			        atributi.setLineWrap(true);
			        atributi.setWrapStyleWord(true);
			        atributi.setOpaque(false);

			        // Viena Pokemona panelis
			        JPanel pokemonPanelis = new JPanel(new BorderLayout(10, 0));

			        pokemonPanelis.add(attelaLauks, BorderLayout.WEST);
			        pokemonPanelis.add(atributi, BorderLayout.CENTER);

			        sarakstaPanelis.add(pokemonPanelis);
			    }

			    // Scroll pane, ja Pokemonu ir daudz
			    JScrollPane ritjosla = new JScrollPane(
			            sarakstaPanelis,
			            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
			            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

			    ritjosla.setPreferredSize(new Dimension(550, 450));

			    JOptionPane.showMessageDialog(null, ritjosla,
			            "Pokémonu saraksts", JOptionPane.INFORMATION_MESSAGE);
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
			if (izvele != null)
			    Skana.klikskana();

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
			Skana.klikskana();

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
		// Speles progresa parvaldiba
		private static void parvalditSpelesProgresu() {

		    String[] izveles = {
		        "Saglabāt spēli",
		        "Ielādēt spēli",
		        "Sākt no jauna"
		    };

		    int izvele = JOptionPane.showOptionDialog(null,
		            "Ko vēlies darīt ar spēles progresu?",
		            "Spēles progress",
		            JOptionPane.DEFAULT_OPTION,
		            JOptionPane.QUESTION_MESSAGE,
		            null, izveles, izveles[0]);

		    if (izvele == -1)
		        return;

		    Skana.klikskana();

		    switch (izvele) {

		    case 0:
		        Saglabasana.saglabat(pokemoni);
		        break;

		    case 1:
		        if (!Saglabasana.irSaglabajums()) {
		            JOptionPane.showMessageDialog(null,
		                    "Nav atrasts saglabājuma fails!");
		            break;
		        }

		        int ieladesana = JOptionPane.showConfirmDialog(null,
		                "Vai vēlies ielādēt saglabājumu?\n"
		                + "Esošais progress tiks aizvietots.",
		                "Ielādēt spēli",
		                JOptionPane.YES_NO_OPTION);

		        if (ieladesana == JOptionPane.YES_OPTION) {
		            Saglabasana.ieladet(pokemoni);
		        }
		        break;

		    case 2:
		        int apstiprinajums = JOptionPane.showConfirmDialog(null,
		                "Vai tiešām vēlies sākt no jauna?\n"
		                + "Viss progress tiks dzēsts!",
		                "Sākt no jauna",
		                JOptionPane.YES_NO_OPTION,
		                JOptionPane.WARNING_MESSAGE);

		        if (apstiprinajums == JOptionPane.YES_OPTION) {

		            if (Saglabasana.dzestSaglabajumu()) {
		                pokemoni.clear();

		                JOptionPane.showMessageDialog(null,
		                        "Progress veiksmīgi izdzēsts!");
		            } else {
		                JOptionPane.showMessageDialog(null,
		                        "Neizdevās izdzēst saglabājuma failu!");
		            }
		        }
		        break;
		    }
		}

}