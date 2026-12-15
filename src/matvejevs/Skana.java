package matvejevs;

import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Skana {

	private static Clip clip;

	// Skanas atskanosana
	public static void atskanot(String failaNosaukums) {

		try {
			URL resurss = Skana.class.getResource("/skanas/" + failaNosaukums);

			if (resurss == null) {
				System.out.println("Skanas fails nav atrasts: " + failaNosaukums);
				return;
			}

			// Aptur ieprieksejo skanu
			if (clip != null) {
				clip.stop();
				clip.close();
			}

			AudioInputStream audio = AudioSystem.getAudioInputStream(resurss);

			clip = AudioSystem.getClip();
			clip.open(audio);

			audio.close();

			clip.start();

		} catch (Exception e) {
			System.out.println("Neizdevas atskanot skanu: " + e.getMessage());
		}
	}
	
	// Klikskanas atskanosana
	public static void klikskana() {
	    atskanot("click.wav");
	}
	
	// Uzbrukuma skanas atskanosana
	public static void uzbrukumaSkana() {
	    atskanot("attack.wav");
	}

	// Pokemona izveidosanas skanas atskanosana
	public static void izveidosanasSkana() {
	    atskanot("create.wav");
	}
}
