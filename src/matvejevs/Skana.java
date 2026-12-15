package matvejevs;

import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Skana {

    private static Clip clickClip;
    private static Clip attackClip;
    private static Clip createClip;
    private static Clip backgroundClip;

    // Skanu ieladesana
    public static void ieladetSkanas() {
        clickClip = ieladetSkanu("click.wav");
        attackClip = ieladetSkanu("attack.wav");
        createClip = ieladetSkanu("create.wav");
        backgroundClip = ieladetSkanu("background.wav");
    }

    // Vienas skanas ieladesana
    private static Clip ieladetSkanu(String failaNosaukums) {
        try {
            URL resurss = Skana.class.getResource("/skanas/" + failaNosaukums);

            if (resurss == null) {
                System.out.println("Skanas fails nav atrasts: " + failaNosaukums);
                return null;
            }

            AudioInputStream audio = AudioSystem.getAudioInputStream(resurss);
            Clip skana = AudioSystem.getClip();
            skana.open(audio);
            audio.close();

            return skana;

        } catch (Exception e) {
            System.out.println("Neizdevas ieladet skanu: " + failaNosaukums
                    + " - " + e.getMessage());
            return null;
        }
    }

    // Skanas atskanosana
    private static void atskanot(Clip skana) {
        if (skana != null) {
            if (skana.isRunning())
                skana.stop();

            skana.setFramePosition(0);
            skana.start();
        }
    }

    // Klikskanas atskanosana
    public static void klikskana() {
        atskanot(clickClip);
    }

    // Uzbrukuma skanas atskanosana
    public static void uzbrukumaSkana() {
        atskanot(attackClip);
    }

    // Pokemona izveidosanas skanas atskanosana
    public static void izveidosanasSkana() {
        atskanot(createClip);
    }

    // Fona muzikas atskanosana
    public static void saktFonaMuziku() {
        if (backgroundClip != null) {
            backgroundClip.setFramePosition(0);
            backgroundClip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    // Fona muzikas apturesana
    public static void apturetFonaMuziku() {
        if (backgroundClip != null) {
            backgroundClip.stop();
            backgroundClip.close();
        }
    }
}