// Underklass för programmerare
public class Programmerare extends Personal {
    String programSprak;

    public String getProgramSprak() { return programSprak; }

    @Override
    public String toString() {
        return namn + " (Programmerare, " + programSprak + ", " + avdelning + ", " + lon + " kr)";
    }
}
