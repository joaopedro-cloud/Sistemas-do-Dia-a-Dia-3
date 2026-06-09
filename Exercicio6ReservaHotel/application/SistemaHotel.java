package Exercicio6ReservaHotel.application;

import Exercicio6ReservaHotel.entities.Hospede;
import Exercicio6ReservaHotel.entities.Pagamento;
import Exercicio6ReservaHotel.entities.Quarto;
import Exercicio6ReservaHotel.entities.Reserva;

public class SistemaHotel {
    public static void main(String[] args) {
        Hospede hospede = new Hospede("João", "joao@email.com");
        Quarto quarto = new Quarto(101, 200, true);

        if (!quarto.isDisponivel()) {
            System.out.println("Nenhum quarto disponível.");
            return;
        }

        Reserva reserva = new Reserva(hospede, quarto, 6);

        System.out.println("Valor Total: R$ " + reserva.calcularValorTotal());

        Pagamento pagamento = new Pagamento(FormaPagamento.CARTAO);

        if (!pagamento.validarPagamento()) {
            System.out.println("Pagamento recusado.");
        } else {
            System.out.println("Reserva confirmada.");
        }
    }
}