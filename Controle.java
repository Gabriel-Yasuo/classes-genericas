package cadastro;

public class Controle {

    public static void main(String[] args) {

        Modelo<String, Integer> cliente1 = new Modelo<>(
            "Gabriel",
            "Silva",
            22,
            "Rua das Flores, 100 - Tres Pontas/MG",
            "gabriel.silva@email.com"
        );

        Modelo<String, Integer> cliente2 = new Modelo<>(
            "Ana",
            "Souza",
            30,
            "Av. Brasil, 450 - Belo Horizonte/MG",
            "ana.souza@email.com"
        );

        cliente1.imprimirDados();
        System.out.println();
        cliente2.imprimirDados();
    }
}
