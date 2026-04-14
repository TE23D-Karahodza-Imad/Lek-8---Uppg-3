// Orm implementerar INTE Ljud - ormar är tysta
public class Orm extends Djur {
    public Orm(String namn) { super(namn); }

    @Override public void äta() { System.out.println(namn + " sväljer musen hel."); }
    @Override public void röraSignPå() { System.out.println(namn + " glider tyst fram."); }
}
