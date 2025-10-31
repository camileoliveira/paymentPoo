package payment;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class PagamentoBoleto extends MetodoPagamento {
	private String codigoDeBarras;
	public LocalDate dataVencimento;
	private static final Set<String> codigosUsados = new HashSet<>(); // aqui eu vou criar uma tabela (hash) para
																		// armazenar todos os códigos já usados e assim
																		// evitar duplicações, o set já evita
																		// duplicações, por isso não usei o list

	public PagamentoBoleto(double valor, String codigoDeBarras, LocalDate dataVencimento) {
		super(valor);
		this.codigoDeBarras = codigoDeBarras;
		this.dataVencimento = dataVencimento;

		if (codigosUsados.contains(codigoDeBarras)) {
			throw new IllegalArgumentException("Esse código de barras já está registrado.");
		}

		// se não contiver, aí eu crio o construtor e add o novo codigo lá na tabela
		this.codigoDeBarras = codigoDeBarras;
		codigosUsados.add(codigoDeBarras);
	};

	public String getCodigoDeBarras() {
		return codigoDeBarras;
	};

	@Override
	public void efetuarPagamento() {
		if (dataVencimento.isBefore(LocalDate.now())) {
			System.out.println("“Boleto\n" + "inválido. Data de vencimento expirada.”");
		} else {
			System.out.println("Boleto " + codigoDeBarras + " no valor de R$" + valor + " pago. Aguardando compensação");
		}

	}

	@Override
	public void exibirRecibo() {
		System.out.println("Pagamento com Boleto");
		System.out.println("Código de Barras: " + codigoDeBarras);
		System.out.println("Data de Vencimento: " + dataVencimento);
		System.out.println("Valor: R$ " + valor);

	}
};
