package Exercicio6ReservaHotel.entities;

import Exercicio6ReservaHotel.application.FormaPagamento;

public class Pagamento {
    private FormaPagamento formaPagamento;

    public Pagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public boolean validarPagamento() {
        return true;
    }
}