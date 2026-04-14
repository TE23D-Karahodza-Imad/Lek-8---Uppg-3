da// Abstrakt basklass Djur
public abstract class Djur {
    protected String namn;

    public Djur(String namn) {
        this.namn = namn;
    }

    public String getNamn() { return namn; }

    // Abstrakta metoder - måste implementeras
    public abstract void äta();
    public abstract void röraSignPå();

    // Konkret metod
    public void visaInfo() {
        System.out.println("Djur: " + namn + " (" + getClass().getSimpleName() + ")");
    }
