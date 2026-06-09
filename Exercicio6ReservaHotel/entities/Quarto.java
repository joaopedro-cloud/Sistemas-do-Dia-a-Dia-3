package Exercicio6ReservaHotel.entities;

public class Quarto {
    private int numero;
    private double valorDiaria;
    private boolean disponivel;

    public Quarto(int numero, double valorDiaria, boolean disponivel) {
        this.numero = numero;
        this.valorDiaria = valorDiaria;
        this.disponivel = disponivel;
    }

    public double getValorDiaria() { return valorDiaria; }
    public boolean isDisponivel() { return disponivel; }
}