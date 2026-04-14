public class Lejon extends Djur implements Ljud {
    public Lejon(String namn) { super(namn); }

    @Override public void äta() { System.out.println(namn + " äter kött."); }
    @Override public void röraSignPå() { System.out.println(namn + " smyger fram."); }
    @Override public void görLjud() { System.out.println("RAAWR!"); }
}
