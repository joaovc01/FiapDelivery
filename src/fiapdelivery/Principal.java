package fiapdelivery;

public class Principal {

    public static void main(String[] args) {

        Caminhao caminhao = new Caminhao("ABC1234", 500.0, 4);
        Pacote pacote = new Pacote("BR999", 10.5, "Pendente");

        Rota rota = new Rota(pacote, caminhao);
        rota.iniciarEntrega();

        Moto moto = new Moto("XYZ9876", 30.0, true);
        Pacote pacoteMoto = new Pacote("BR888", 2.0, "Pendente");

        Rota rotaMoto = new Rota(pacoteMoto, moto);
        rotaMoto.iniciarEntrega();
    }
}