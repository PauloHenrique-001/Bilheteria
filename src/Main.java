import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Ingresso ingresso = new Ingresso("Demon Slayer", true, 25);
        Ingresso meia = new Meia("Demon Slayer", true, 25);
        Ingresso familia = new Familia("Demon Slayer", true, 25, 5);

        Ingresso[] ingressos = {ingresso,meia,familia};
        Arrays.stream(ingressos).toList().forEach(System.out::println);

    }
}
