package Exercicio6ReservaHotel.entities;

public class Hospede {
    private String nome;
    private String email;

    public Hospede(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}