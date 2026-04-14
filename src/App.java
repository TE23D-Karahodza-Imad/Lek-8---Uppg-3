// Uppgift lek 8 uppg 3: Polymorfism, abstract klasser & paket
// Djurpark med abstract Djur, interface Ljud, konkreta klasser

public class App {
    public static void main(String[] args) {

        // Polymorfism: skapa array med abstract typ
        Djur[] djurpark = {
            new Lejon("Simba"),
            new Pingvin("Pingu"),
            new Orm("Naja")
        };

        System.out.println("=== Djurparkens djur ===");
        for (Djur d : djurpark) {
            System.out.println();
            d.visaInfo();
            d.äta();         // abstrakt metod - överskuggad i varje klass
            d.röraSignPå();  // abstrakt metod - överskuggad i varje klass

            // Kontrollera om djuret implementerar Ljud (instanceof-koll)
            if (d instanceof Ljud) {
                ((Ljud) d).görLjud(); // anropa interface-metod
            }
        }

        System.out.println();
        System.out.println("=== Alla djur som kan göra ljud ===");
        for (Djur d : djurpark) {
            if (d instanceof Ljud) {
                System.out.print(d.getNamn() + ": ");
                ((Ljud) d).görLjud();
            }
        }
    }
}
