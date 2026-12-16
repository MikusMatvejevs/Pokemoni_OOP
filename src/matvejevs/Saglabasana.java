package matvejevs;

import java.util.ArrayList;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.PrintWriter;

import javax.swing.JOptionPane;

public class Saglabasana {

    private static final String FAILA_NOSAUKUMS = "saglabajums.txt";
    private static final String SAGLABAJUMA_FORMATS = "POKEMON_SAVE_V2";

    // Parbauda vai saglabajuma fails eksiste
    public static boolean irSaglabajums() {
        File fails = new File(FAILA_NOSAUKUMS);
        return fails.exists();
    }

    // Speles saglabasana
    public static void saglabat(ArrayList<Pokemons> pokemoni) {
        try (PrintWriter rakstitajs = new PrintWriter(
                new FileWriter(FAILA_NOSAUKUMS))) {

            // Formata versija
            rakstitajs.println(SAGLABAJUMA_FORMATS);
            rakstitajs.println(pokemoni.size());

            for (Pokemons p : pokemoni) {
                rakstitajs.println(p.noteiktTipu());
                rakstitajs.println(p.getVards());
                rakstitajs.println(p.getTreneris());
                rakstitajs.println(p.getLimenis());
                rakstitajs.println(p.getDziviba());
                rakstitajs.println(p.getMaxDziviba());
                rakstitajs.println(p.getSpeks());
                rakstitajs.println(p.getAttelaNumurs());
                rakstitajs.println(p.irIzvairas());
                rakstitajs.println(p.irParalizets());
                rakstitajs.println(p.getUzvaras());
            }

            JOptionPane.showMessageDialog(null,
                    "Spēle veiksmīgi saglabāta!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Neizdevās saglabāt spēli!\n" + e.getMessage());
        }
    }

    // Speles ieladesana
    public static boolean ieladet(ArrayList<Pokemons> pokemoni) {

        if (!irSaglabajums())
            return false;

        ArrayList<Pokemons> ieladetiePokemoni = new ArrayList<Pokemons>();

        try (BufferedReader lasitajs = new BufferedReader(
                new FileReader(FAILA_NOSAUKUMS))) {

            String pirmaRinda = lasitajs.readLine();
            boolean jaunaisFormats = SAGLABAJUMA_FORMATS.equals(pirmaRinda);

            int skaits;

            if (jaunaisFormats)
                skaits = Integer.parseInt(lasitajs.readLine());
            else
                skaits = Integer.parseInt(pirmaRinda);

            if (skaits < 0)
                throw new Exception("Nederīgs Pokémonu skaits!");

            for (int i = 0; i < skaits; i++) {

                String tips = lasitajs.readLine();
                String vards = lasitajs.readLine();
                String treneris = lasitajs.readLine();

                int limenis = Integer.parseInt(lasitajs.readLine());
                int dziviba = Integer.parseInt(lasitajs.readLine());
                int maxDziviba = Integer.parseInt(lasitajs.readLine());
                int speks = Integer.parseInt(lasitajs.readLine());
                int attelaNumurs = Integer.parseInt(lasitajs.readLine());

                boolean izvairas = Boolean.parseBoolean(lasitajs.readLine());
                boolean paralizets = Boolean.parseBoolean(lasitajs.readLine());

                int uzvaras = 0;

                if (jaunaisFormats) {
                    uzvaras = Integer.parseInt(lasitajs.readLine());
                } else {
                    // Vecaja formata uzvaru rinda var ari nebut
                    lasitajs.mark(1000);
                    String nakamaRinda = lasitajs.readLine();

                    if (nakamaRinda != null && nakamaRinda.matches("\\d+")) {
                        uzvaras = Integer.parseInt(nakamaRinda);
                    } else if (nakamaRinda != null) {
                        lasitajs.reset();
                    }
                }

                Pokemons p;

                if ("Elektriskais".equals(tips)) {
                    p = new ElektriskaisP(vards, treneris, limenis);
                } else if ("Ūdens".equals(tips)) {
                    p = new UdensP(vards, treneris, limenis);
                } else {
                    throw new Exception("Nezināms Pokémon tips: " + tips);
                }

                p.atjaunotSaglabatosDatus(limenis, dziviba,
                        maxDziviba, speks, attelaNumurs,
                        izvairas, paralizets, uzvaras);

                ieladetiePokemoni.add(p);
            }

            // Aizvieto esosos Pokemonus ar ieladetajiem
            pokemoni.clear();
            pokemoni.addAll(ieladetiePokemoni);

            JOptionPane.showMessageDialog(null,
                    "Saglabātā spēle veiksmīgi ielādēta!");

            return true;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Neizdevās ielādēt spēli!\n" + e.getMessage());

            return false;
        }
    }

    // Saglabajuma dzesana
    public static boolean dzestSaglabajumu() {
        File fails = new File(FAILA_NOSAUKUMS);

        if (!fails.exists())
            return true;

        return fails.delete();
    }
}