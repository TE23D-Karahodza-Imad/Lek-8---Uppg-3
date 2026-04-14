public class Pingvin extends Djur implements Ljud {
    public Pingvin(String namn) { super(namn); }

    @Override public void äta() { System.out.println(namn + " äter fisk."); }
    @Override public void röraSignPå() { System.out.println(namn + " wadlar fram."); }
    @Override public void görLjud() { System.out.println("Kvack kvack!"); }
}
