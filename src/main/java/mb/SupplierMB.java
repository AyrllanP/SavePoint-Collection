package mb;

import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;
import domain.Supplier;
import persistence.SupplierPersistence;

@Named("supplierMB")
@ViewScoped
public class SupplierMB implements Serializable {

	private static final long serialVersionUID = 1L;
	private Supplier supplier = new Supplier();
	private List<Supplier> listSuppliers;
	@Inject
	private SupplierPersistence persistence;

	@PostConstruct
	public void init() {
		this.listSuppliers = persistence.findAllSuppliers();
	}

	public void saveOrUpdateSupplier() {
		persistence.saveOrUpdateSupplier(supplier);
		this.supplier = new Supplier();
		this.listSuppliers = persistence.findAllSuppliers();
	}

	public void deleteSupplier() {
		persistence.deleteSupplier(supplier);
		this.listSuppliers = persistence.findAllSuppliers();
	}

	public void cleanSupplier() {
		this.supplier = new Supplier();
	}


	public Supplier getSupplier() {
		return supplier;
	}
	
	public void setSupplier(Supplier supplier) {
		this.supplier = supplier;
	}

	public List<Supplier> getListSuppliers() {
		return listSuppliers;
	}

	public void setListSuppliers(List<Supplier> list) {
		this.listSuppliers = list;
	}
}
