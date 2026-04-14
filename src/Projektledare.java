// Underklass för projektledare
public class Projektledare extends Personal {
    int antalProjekt;

    public int getAntalProjekt() { return antalProjekt; }

    @Override
    public String toString() {
        return namn + " (Projektledare, " + antalProjekt + " projekt, " + avdelning + ", " + lon + " kr)";
    }
}
