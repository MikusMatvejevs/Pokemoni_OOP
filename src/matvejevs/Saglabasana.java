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

    // Parbauda vai saglabajuma fails eksiste
    public static boolean irSaglabajums() {
        File fails = new File(FAILA_NOSAUKUMS);
        return fails.exists();
    }

    // Speles saglabasana
    public static void saglabat(ArrayList<Pokemons> pokemoni) {
        try {
            PrintWriter rakstitajs = new PrintWriter(
                    new FileWriter(FAILA_NOSAUKUMS));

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

            rakstitajs.close();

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

        try (BufferedReader lasitajs = new BufferedReader(
		        new FileReader(FAILA_NOSAUKUMS))) {
            int skaits = Integer.parseInt(lasitajs.readLine());

            if (skaits < 0)
                throw new Exception("Nederīgs Pokémonu skaits!");

            ArrayList<Pokemons> ieladetiePokemoni = new ArrayList<Pokemons>();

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

                Pokemons p;

                if (tips.equals("Elektriskais")) {
                    p = new ElektriskaisP(vards, treneris, limenis);
                } else if (tips.equals("Ūdens")) {
                    p = new UdensP(vards, treneris, limenis);
                } else {
                    throw new Exception("Nezināms Pokémon tips: " + tips);
                }

                p.atjaunotSaglabatosDatus(limenis, dziviba,
                        maxDziviba, speks, attelaNumurs,
                        izvairas, paralizets);

                ieladetiePokemoni.add(p);
            }

            lasitajs.close();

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