package payment;


public abstract class MetodoPagamento {
	public double valor;
	
	public MetodoPagamento(double valor) {
		this.valor = valor;
	};
	
	public abstract void efetuarPagamento();
	
	
	public abstract void exibirRecibo();

};
