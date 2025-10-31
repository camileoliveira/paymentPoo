package payment;

public class PagamentoCartaoCredito extends MetodoPagamento implements Reembolsavel {
	public String numeroCartao;

	public PagamentoCartaoCredito(double valor, String numeroCartao) {
		super(valor);
		this.numeroCartao = numeroCartao;
	}

	@Override
	public void efetuarPagamento() {
		System.out.println("Pagamento de R$" + valor + " aprovado no cartão N°: " + numeroCartao);

	}

	@Override
	public void exibirRecibo() {
		System.out.println("Pagamento com Cartão de Crédito");
		System.out.println("Número do Cartão: " + numeroCartao);
		System.out.println("Valor: R$ " + valor);
	}

	@Override
	public void reembolsar() {
		System.out.println("Pagamento de R$" + valor + " reembolsado no cartão N°: " + numeroCartao);

	}

};
