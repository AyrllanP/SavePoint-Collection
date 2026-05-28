package mb;

import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;
import domain.Product;
import persistence.ProductPersistence;

@Named("productMB")
@ViewScoped
public class ProductMB implements Serializable {

	private static final long serialVersionUID = 1L;
	private Product product = new Product();
	private List<Product> listProduct;
	@Inject
	private ProductPersistence persistence;

	@PostConstruct
	public void init() {
		this.listProduct = persistence.findAllProducts();
	}

	public void saveOrUpdateProduct() {
		persistence.saveOrUpdateProducts(product);
		this.product = new Product();
		this.listProduct = persistence.findAllProducts();
	}

	public void deleteProduct() {
		persistence.deleteProduct(product);
		this.listProduct = persistence.findAllProducts();
	}

	public void cleanProduct() {
		this.product = new Product();
	}


	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public List<Product> getListProducts() {
		return listProduct;
	}

	public void setListProducts(List<Product> list) {
		this.listProduct = list;
	}
}
