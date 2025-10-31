package payment;

public class PagamentoPix extends MetodoPagamento implements Reembolsavel{
	public String chavePix;

	public PagamentoPix(double valor, String chavePix) {
		super(valor);
		this.chavePix = chavePix;
	
	}
	
	@Override
	public void reembolsar() {
	System.out.println("Devolução PIX de R$" + valor + " para a chave de origem: " + chavePix + "solicitada.");
	};
	
	@Override
	public void efetuarPagamento() {
		System.out.println("Pagamento instantâneo de R$" + valor + " via PIX para a chave: " + chavePix + " realizado com sucesso.");
	}
	
	public void exibirRecibo() {
		System.out.println("Pagamento com Pix");
        System.out.println("Chave Pix: " + chavePix);
        System.out.println("Valor: R$ " + valor);
	}

	

	
	

}
