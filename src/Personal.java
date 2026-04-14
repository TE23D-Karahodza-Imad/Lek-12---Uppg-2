// Abstrakt basklass för all personal
public abstract class Personal {
    String typ;
    String namn;
    long personnummer; // Använd long – personnummer kan vara 10-12 siffror
    int lon;
    String avdelning;

    public String getNamn()       { return namn; }
    public int getLon()           { return lon; }
    public String getAvdelning()  { return avdelning; }
    public String getTyp()        { return typ; }

    @Override
    public String toString() {
        return namn + " (" + typ + ", " + avdelning + ", " + lon + " kr)";
    }
}
