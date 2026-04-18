package fiapdelivery;


public class Caminhao extends Veiculo {

    private int quantidadeEixos;

   
    public Caminhao(String placa, double capacidadeKg, int quantidadeEixos) {
        super(placa, capacidadeKg);
        this.quantidadeEixos = quantidadeEixos;
    }

    public int getQuantidadeEixos() {
        return quantidadeEixos;
    }
}