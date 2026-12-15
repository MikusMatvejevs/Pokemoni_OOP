
package matvejevs;

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

public class PokemonuAtteli {

	// Pokemonu attelu ielade
	public static ImageIcon ieladetAttelu(Pokemons p, String stavoklis) {

		String tips;

		if (p.noteiktTipu().equals("Elektriskais"))
			tips = "elektriskais";
		else
			tips = "udens";

		String nosaukums = tips + p.getAttelaNumurs()
				+ "_" + stavoklis + ".png";

		URL resurss = PokemonuAtteli.class.getResource("/atteli/" + nosaukums);

		if (resurss == null) {
			System.out.println("Nav atrasts attels: " + nosaukums);
			return null;
		}

		Image bilde = new ImageIcon(resurss).getImage();
		bilde = bilde.getScaledInstance(190, 160, Image.SCALE_SMOOTH);

		return new ImageIcon(bilde);
	}
}
