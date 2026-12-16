package matvejevs;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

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
					String speletajaStavoklis = "idle";
					String datoraStavoklis = "idle";
					// Speletaja gajiens
					if (speletajs.izlaistGajienu()) {
					    speletajaStavoklis = "paralyzed";
					    gaita += speletajs.getVards() + " ir paralizēts un izlaiž gājienu!\n";
					}else {
						String[] darbibas = { "Uzbrukt", "Izvairīties", "Padoties" };

						String informacija = "Tavs Pokémon: " + speletajs.getVards()
								+ "\nDzīvība: " + speletajs.getDziviba() + "/" + speletajs.getMaxDziviba()
								+ "\n\nPretinieks: " + dators.getVards()
								+ "\nDzīvība: " + dators.getDziviba() + "/" + dators.getMaxDziviba()
								+ "\n\nIzvēlies savu gājienu:";

						JPanel kaujasPanelis = izveidotKaujasPaneli(
						        speletajs, dators, informacija,
						        speletajaStavoklis, datoraStavoklis);

						int izvele = JOptionPane.showOptionDialog(null, kaujasPanelis,
						        "Tavs gājiens", JOptionPane.DEFAULT_OPTION,
						        JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]);

						if (izvele == -1)
							return;

						if (izvele == 2) {
							padevas = true;
							break;
						}

						if (izvele == 0) {
							Skana.uzbrukumaSkana();

						    speletajaStavoklis = "attack";
						    gaita += veiktUzbrukumu(speletajs, dators);

						} else {
						    speletajs.izvairities();
						    gaita += speletajs.getVards() + " gatavojas izvairīties!\n";
						}
					}

					// Datora gajiens
					if (dators.irDzivs()) {

						if (dators.izlaistGajienu()) {
						    datoraStavoklis = "paralyzed";
						    gaita += dators.getVards() + " ir paralizēts un izlaiž gājienu!\n";
						} else {
							int datoraIzvele = izveletiesDatoraGajienu(dators);

							if (datoraIzvele == 0) {
								Skana.uzbrukumaSkana();
							    datoraStavoklis = "attack";
							    gaita += veiktUzbrukumu(dators, speletajs);
							} else {
								dators.izvairities();
								gaita += dators.getVards() + " gatavojas izvairīties!\n";
							}
						}
					}

					gaita += "\n" + speletajs.getVards() + " HP: " + speletajs.getDziviba()
							+ " | " + dators.getVards() + " HP: " + dators.getDziviba();

					JPanel rezultatuPanelis = izveidotKaujasPaneli(
					        speletajs, dators, gaita,
					        speletajaStavoklis, datoraStavoklis);

					JOptionPane.showMessageDialog(null, rezultatuPanelis,
					        "Pokémonu turnīrs", JOptionPane.INFORMATION_MESSAGE);

					gajiens++;
				}

				// Turnira rezultats
				String rezultats;
				Pokemons uzvaretajs = null;

				if (padevas) {
				    uzvaretajs = dators;
				    rezultats = "Tu padevies! Uzvarēja " + dators.getVards() + "!";
				}
				else if (!speletajs.irDzivs()) {
				    uzvaretajs = dators;
				    rezultats = "Uzvarēja " + dators.getVards() + "!";
				}
				else if (!dators.irDzivs()) {
				    uzvaretajs = speletajs;
				    rezultats = "Uzvarēja " + speletajs.getVards() + "!";
				}
				else if (speletajs.getDziviba() > dators.getDziviba()) {
				    uzvaretajs = speletajs;
				    rezultats = "Pēc 30 gājieniem uzvarēja " + speletajs.getVards() + "!";
				}
				else if (dators.getDziviba() > speletajs.getDziviba()) {
				    uzvaretajs = dators;
				    rezultats = "Pēc 30 gājieniem uzvarēja " + dators.getVards() + "!";
				}
				else {
				    rezultats = "Turnīrs beidzās neizšķirti!";
				}

				// Pievieno uzvaru uzvaretajam Pokemonam
				if (uzvaretajs != null) {
				    uzvaretajs.pievienotUzvaru();

				    int vajadzigasUzvaras = uzvaretajs.vajadziguUzvaruSkaits();

				    rezultats += "\n\n" + uzvaretajs.getVards() + " ieguva uzvaru!";

				    if (vajadzigasUzvaras > 0) {
				        rezultats += "\nUzvaras: " + uzvaretajs.getUzvaras()
				                + "/" + vajadzigasUzvaras;
				    } else {
				        rezultats += "\nSasniegts maksimālais līmenis!";
				    }
				}
				
				String beiguTeksts = rezultats + "\n\n"
				        + speletajs.getVards() + " HP: " + speletajs.getDziviba() + "\n"
				        + dators.getVards() + " HP: " + dators.getDziviba();

				JPanel beiguPanelis = izveidotKaujasPaneli(
				        speletajs, dators, beiguTeksts, "idle", "idle");

				JOptionPane.showMessageDialog(null, beiguPanelis,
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

				// Udens Pokemonam ir iespeja atjaunot dzivibu
				if (uzbrucejs instanceof UdensP) {

				    if (uzbrucejs.getDziviba() < uzbrucejs.getMaxDziviba()
				            && ((UdensP) uzbrucejs).atjaunoties()) {

				        uzbrucejs.dziedet(10);

				        pazinojums += uzbrucejs.getVards()
				                + " atjaunoja 10 HP!\n";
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

			// Viena Pokemona attelosana
			private static JPanel izveidotPokemonuPaneli(Pokemons p, String stavoklis) {

				if (!p.irDzivs())
					stavoklis = "defeated";
				else if (p.irParalizets())
					stavoklis = "paralyzed";

				JPanel panelis = new JPanel(new BorderLayout(5, 5));
				panelis.setBorder(BorderFactory.createTitledBorder(p.getVards()));

				ImageIcon attels = PokemonuAtteli.ieladetAttelu(p, stavoklis);

				JLabel attelaLauks;

				if (attels == null)
					attelaLauks = new JLabel("Attēls nav atrasts", SwingConstants.CENTER);
				else
					attelaLauks = new JLabel(attels, SwingConstants.CENTER);

				JLabel dziviba = new JLabel(
						"HP: " + p.getDziviba() + " / " + p.getMaxDziviba(),
						SwingConstants.CENTER);

				panelis.add(attelaLauks, BorderLayout.CENTER);
				panelis.add(dziviba, BorderLayout.SOUTH);

				return panelis;
			}
			

			// Abu Pokemonu kaujas panelis
			private static JPanel izveidotKaujasPaneli(
					Pokemons speletajs, Pokemons dators, String pazinojums,
					String speletajaStavoklis, String datoraStavoklis) {

				JPanel panelis = new JPanel(new BorderLayout(10, 10));
				panelis.setPreferredSize(new Dimension(540, 300));

				JTextArea teksts = new JTextArea(pazinojums, 4, 38);
				teksts.setEditable(false);
				teksts.setLineWrap(true);
				teksts.setWrapStyleWord(true);
				teksts.setOpaque(false);

				JPanel pokemonuPanelis = new JPanel(new GridLayout(1, 2, 15, 0));

				pokemonuPanelis.add(
						izveidotPokemonuPaneli(speletajs, speletajaStavoklis));

				pokemonuPanelis.add(
						izveidotPokemonuPaneli(dators, datoraStavoklis));

				panelis.add(teksts, BorderLayout.NORTH);
				panelis.add(pokemonuPanelis, BorderLayout.CENTER);

				return panelis;
			}


}
