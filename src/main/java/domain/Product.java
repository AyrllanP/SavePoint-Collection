package domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.*;

@Entity
@Table(name = "produto")
public class Product implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 120)
	private String nome;
	@Temporal(TemporalType.DATE)
	private Date lancamentoData;
	private BigDecimal preco;
	@Column(name = "midia_digital")
	private Boolean midiaDigital;
	@ManyToOne
	@JoinColumn(name = "id_fabricante")
	private Supplier supplier;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Date getLancamentoData() {
		return lancamentoData;
	}

	public void setLancamentoData(Date lancamentoData) {
		this.lancamentoData = lancamentoData;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public Boolean getMidiaDigital() {
		return midiaDigital;
	}

	public void setMidiaDigital(Boolean midiaDigital) {
		this.midiaDigital = midiaDigital;
	}

	public Supplier getSupplier() {
		return supplier;
	}

	public void setSupplier(Supplier supplier) {
		this.supplier = supplier;
	}

}