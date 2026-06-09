package Exercicio6ReservaHotel.entities;

public class Reserva {
    private Hospede hospede;
    private Quarto quarto;
    private int diarias;

    public Reserva(Hospede hospede, Quarto quarto, int diarias) {
        this.hospede = hospede;
        this.quarto = quarto;
        this.diarias = diarias;
    }

    public double calcularValorTotal() {
        double total = quarto.getValorDiaria() * diarias;
        if (diarias > 5) total *= 0.90;
        return total;
    }
}