import org.graalvm.polyglot.*;

public class PolyglotCoinToss {

    // Funcție R: Calculează probabilitatea P(X ≤ x) pentru distribuția binomială
    private static double Bino(int n, int x) {
        Context polyglot = Context.newBuilder().allowAllAccess(true).build();
        polyglot.getBindings("R").putMember("n", n);
        polyglot.getBindings("R").putMember("x", x);
        Value result = polyglot.eval("R",
                "pbinom(x, n, 0.5)");
        double probability = result.asDouble();
        polyglot.close();
        return probability;
    }

    // Funcția principală
    public static void main(String[] args) {
        Context polyglot = Context.newBuilder().allowAllAccess(true).build();
        polyglot.eval("python",
                "a = int(input('Introduceți numărul de aruncări ale monedei: '))\n" +
                        "b = int(input('Introduceți x (1 ≤ x ≤ nr aruncari): '))\n");

        int n= polyglot.getBindings("python").getMember("a").asInt();
        int x= polyglot.getBindings("python").getMember("b").asInt();

        if (x < 1 || x > n) {
            System.out.println("Eroare: x trebuie să fie între 1 și " + n);
            return;
        }

        System.out.printf("Probabilitatea de a obține cel mult %d pajuri din %d aruncări: %.5f%n", x, n, Bino(n, x));
    }
}