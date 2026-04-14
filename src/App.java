import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.*;

public class App {

    public static void main(String[] args) throws Exception {

        // Registrera vår custom deserializer för att hantera polymorfism
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(Personal.class, new PersonalDeserializer())
                .create();

        Type personalListType = new TypeToken<List<Personal>>() {}.getType();

        // Läs in JSON-filen
        List<Personal> personal;
        try (Reader reader = new FileReader("anställda.json")) {
            personal = gson.fromJson(reader, personalListType);
        }

        System.out.println("=== Lek 12: Uppg 2 – Personalsystem ===");
        System.out.println("Antal anställda inlästa: " + personal.size() + "\n");

        // -------------------------------------------------------
        // 1. Sortering och listning (bokstavsordning efter namn)
        // -------------------------------------------------------
        System.out.println("--- 1. Alla anställda (bokstavsordning) ---");
        List<Personal> sorterade = personal.stream()
                .sorted(Comparator.comparing(Personal::getNamn))
                .collect(Collectors.toList());

        for (Personal p : sorterade) {
            System.out.println("  " + p);
        }

        // -------------------------------------------------------
        // 2. Statistik per roll
        // -------------------------------------------------------
        long antalProgrammerare = personal.stream()
                .filter(p -> p instanceof Programmerare)
                .count();
        long antalProjektledare = personal.stream()
                .filter(p -> p instanceof Projektledare)
                .count();

        System.out.println("\n--- 2. Statistik per roll ---");
        System.out.println("  Programmerare:  " + antalProgrammerare);
        System.out.println("  Projektledare:  " + antalProjektledare);

        // -------------------------------------------------------
        // 3. Toppskiktet – 5 anställda med högst lön
        // -------------------------------------------------------
        System.out.println("\n--- 3. Toppskiktet – 5 högst betalda ---");
        List<Personal> topp5 = personal.stream()
                .sorted(Comparator.comparingInt(Personal::getLon).reversed())
                .limit(5)
                .sorted(Comparator.comparing(Personal::getNamn)) // Bokstavsordning
                .collect(Collectors.toList());

        int totalLön = 0;
        for (Personal p : topp5) {
            System.out.println("  " + p.getNamn() + " – " + p.getLon() + " kr");
            totalLön += p.getLon();
        }
        System.out.println("  Total lönesumma (topp 5): " + totalLön + " kr");

        // -------------------------------------------------------
        // XTRA 4. Genomsnittslöner
        // -------------------------------------------------------
        System.out.println("\n--- XTRA 4. Genomsnittslöner ---");

        double medellönAlla = personal.stream()
                .mapToInt(Personal::getLon)
                .average()
                .orElse(0);

        double medellönProg = personal.stream()
                .filter(p -> p instanceof Programmerare)
                .mapToInt(Personal::getLon)
                .average()
                .orElse(0);

        double medellönProjL = personal.stream()
                .filter(p -> p instanceof Projektledare)
                .mapToInt(Personal::getLon)
                .average()
                .orElse(0);

        System.out.printf("  Hela företagets medellön:    %.0f kr%n", medellönAlla);
        System.out.printf("  Medellön Programmerare:      %.0f kr%n", medellönProg);
        System.out.printf("  Medellön Projektledare:      %.0f kr%n", medellönProjL);

        // -------------------------------------------------------
        // XTRA 5. Språkanalys – mest populärt programmeringsspråk
        // -------------------------------------------------------
        System.out.println("\n--- XTRA 5. Populäraste programmeringsspråket ---");

        Map<String, Long> språkFrekvens = personal.stream()
                .filter(p -> p instanceof Programmerare)
                .map(p -> ((Programmerare) p).getProgramSprak())
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        String populärastSpråk = Collections.max(språkFrekvens.entrySet(),
                Map.Entry.comparingByValue()).getKey();

        System.out.println("  Språkfördelning:");
        språkFrekvens.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .forEach(e -> System.out.println("    " + e.getKey() + ": " + e.getValue() + " st"));
        System.out.println("  Mest populärt: " + populärastSpråk);

        // -------------------------------------------------------
        // XTRA 6. Avdelningsrapport – dyraste avdelning
        // -------------------------------------------------------
        System.out.println("\n--- XTRA 6. Avdelningsrapport (totallön) ---");

        Map<String, Integer> avdLöner = personal.stream()
                .collect(Collectors.groupingBy(
                        Personal::getAvdelning,
                        Collectors.summingInt(Personal::getLon)
                ));

        String dyrAstAvd = Collections.max(avdLöner.entrySet(),
                Map.Entry.comparingByValue()).getKey();

        avdLöner.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(e -> System.out.println("  " + e.getKey() + ": " + e.getValue() + " kr"));
        System.out.println("  Dyraste avdelning: " + dyrAstAvd);

        // -------------------------------------------------------
        // XTRA 7. Projektkapacitet – Projektledare med flest projekt
        // -------------------------------------------------------
        System.out.println("\n--- XTRA 7. Projektkapacitet ---");

        Optional<Projektledare> mestProjekt = personal.stream()
                .filter(p -> p instanceof Projektledare)
                .map(p -> (Projektledare) p)
                .max(Comparator.comparingInt(Projektledare::getAntalProjekt));

        mestProjekt.ifPresent(pl ->
                System.out.println("  " + pl.getNamn() + " ansvarar för flest projekt: " + pl.getAntalProjekt())
        );
    }
}
