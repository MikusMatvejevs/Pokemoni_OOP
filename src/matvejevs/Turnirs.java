package matvejevs;

import java.util.ArrayList;

import javax.swing.JOptionPane;

public class Turnirs {

	// Divu Pokemonu turnirs
			public static void turnirs(ArrayList<Pokemons> pokemoni) {
				if (pokemoni.size() < 2) {
					JOptionPane.showMessageDialog(null, "Turnīram nepieciešami vismaz divi Pokémoni!");
					return;
				}

				Pokemons speletajs = izveletiesPokemonu(pokemoni,
				        "Izvēlies savu Pokémonu:");
				if (speletajs == null)
				    return;

				Pokemons dators = izveletiesPokemonu(pokemoni,
				        "Izvēlies otro Pokémonu:");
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
			
			// Pokemonu izvele turniram
			private static Pokemons izveletiesPokemonu(
			        ArrayList<Pokemons> pokemoni, String pazinojums) {

			    String[] izveles = new String[pokemoni.size()];

			    for (int i = 0; i < pokemoni.size(); i++) {
			        izveles[i] = (i + 1) + ". " + pokemoni.get(i).getVards()
			                + " (" + pokemoni.get(i).noteiktTipu() + ")";
			    }

			    String izvele = (String) JOptionPane.showInputDialog(null,
			            pazinojums, "Pokémonu izvēle",
			            JOptionPane.QUESTION_MESSAGE, null, izveles, izveles[0]);

			    if (izvele == null)
			        return null;

			    for (int i = 0; i < izveles.length; i++) {
			        if (izveles[i].equals(izvele))
			            return pokemoni.get(i);
			    }

			    return null;
			}

}
