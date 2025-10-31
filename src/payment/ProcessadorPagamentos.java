package payment;

import java.util.ArrayList;
import java.time.LocalDate;

public class ProcessadorPagamentos {
	
	public void processarTodos(ArrayList<MetodoPagamento> pagamentos) {
		for (MetodoPagamento pagamento : pagamentos) {
			pagamento.efetuarPagamento();
            pagamento.exibirRecibo();
        }
	};
	
	public void reembolsarPagamentosReembolsaveis(ArrayList<MetodoPagamento> pagamentos) {
	    for (MetodoPagamento pagamento : pagamentos) {
	        if (pagamento instanceof Reembolsavel) {
	            Reembolsavel r = (Reembolsavel) pagamento;
	            r.reembolsar();
	        }
	    }
	}

	public static void main(String[] args) {
		ArrayList<MetodoPagamento> pagamentos = new ArrayList<>();

		PagamentoCartaoCredito cartao1 = new PagamentoCartaoCredito(250.00, "1234 5678 9012 3456");

		PagamentoBoleto boleto1 = new PagamentoBoleto(150.00, "12345", LocalDate.of(2025, 8, 20));
		//PagamentoBoleto boleto2 = new PagamentoBoleto(1000.00, "12345", LocalDate.of(2026, 7, 01));
		

		PagamentoPix pix1 = new PagamentoPix(90.00, "ana@email.com");

		pagamentos.add(cartao1);
		pagamentos.add(boleto1);
		//pagamentos.add(boleto2);
		pagamentos.add(pix1);
		
		
		
		
		  new ProcessadorPagamentos().processarTodos(pagamentos);
		  
		  new ProcessadorPagamentos().reembolsarPagamentosReembolsaveis(pagamentos);
		
		

	}

};
