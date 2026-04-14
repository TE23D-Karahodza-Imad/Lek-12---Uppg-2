# Lek 12 – Uppg 2: Personalsystem (JSON + Streams + Polymorfism)

## Vad programmet gör

Läser in `anställda.json` med Gson och analyserar personaldata via Java Streams:

1. Alla anställda sorterade i bokstavsordning
2. Statistik per roll (Programmerare / Projektledare)
3. Toppskiktet – 5 högst betalda anställda
4. *(XTRA)* Genomsnittslöner per roll och hela företaget
5. *(XTRA)* Populäraste programmeringsspråket
6. *(XTRA)* Avdelningsrapport – vilken avdelning kostar mest
7. *(XTRA)* Projektledare med flest projekt

## Viktigt – Gson-biblioteket krävs!

Innan du kan köra koden måste du lägga till Gson JAR-filen i `lib/`-mappen.

1. Ladda ner `gson-2.10.1.jar` från:
   https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar

2. Placera den nedladdade filen i: `lib/gson-2.10.1.jar`

3. Kör sedan programmet från `Lek 12 - Uppg 2/`-mappen.

## Filer

| Fil | Innehåll |
|---|---|
| `src/App.java` | Huvudprogram med alla 7 uppgifter |
| `src/Personal.java` | Abstrakt basklass |
| `src/Programmerare.java` | Underklass med programSprak |
| `src/Projektledare.java` | Underklass med antalProjekt |
| `src/PersonalDeserializer.java` | Custom Gson-deserializer för polymorfism |
| `anställda.json` | 20 anställda (15 programmerare, 5 projektledare) |
