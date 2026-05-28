package persistence;

import java.io.Serializable;
import javax.persistence.*;
import domain.Product;
import java.util.List;

public class ProductPersistence implements Serializable {
	private static final long serialVersionUID = 1L;
	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("savepointPU");

	private EntityManager getManager() {
		return emf.createEntityManager();
	}

	public List<Product> findAllProducts() {
		EntityManager em = getManager();
		try {
			return em.createQuery("from Product", Product.class).getResultList();
		} finally {
			em.close();
		}
	}

	public void saveOrUpdateProducts(Product product) {
		EntityManager em = getManager();
		try {
			em.getTransaction().begin();
			em.merge(product);
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			throw e;
		} finally {
			em.close();
		}
	}

	public void deleteProduct(Product product) {
		EntityManager em = getManager();
		try {
			em.getTransaction().begin();
			Product productDataBase = em.find(Product.class, product.getId());
			if (productDataBase != null) {
				em.remove(productDataBase);
			}
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}

}
