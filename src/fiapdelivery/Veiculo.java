package fiapdelivery;

public abstract class Veiculo {

    private String placa;
    private double capacidadeKg;

    public Veiculo(String placa, double capacidadeKg) {
        this.placa = placa;
        setCapacidadeKg(capacidadeKg);
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidadeKg() {
        return capacidadeKg;
    }

    public void setCapacidadeKg(double capacidadeKg) {
        if (capacidadeKg <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser positiva.");
        }
        this.capacidadeKg = capacidadeKg;
    }
}