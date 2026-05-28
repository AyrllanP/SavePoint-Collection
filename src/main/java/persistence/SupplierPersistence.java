package persistence;

import java.io.Serializable;
import javax.persistence.*;
import domain.Supplier;
import java.util.List;

public class SupplierPersistence implements Serializable {
	private static final long serialVersionUID = 1L;
	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("savepointPU");

	private EntityManager getManager() {
		return emf.createEntityManager();
	}

	public List<Supplier> findAllSuppliers() {
		EntityManager em = getManager();
		try {
			return em.createQuery("from Supplier", Supplier.class).getResultList();
		} finally {
			em.close();
		}
	}

	public void saveOrUpdateSupplier(Supplier fabricante) {
		EntityManager em = getManager();
		try {
			em.getTransaction().begin();
			em.merge(fabricante);
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			throw e;
		} finally {
			em.close();
		}
	}

	public void deleteSupplier(Supplier supplier) {
		EntityManager em = getManager();
		try {
			em.getTransaction().begin();
			Supplier supplierinDataBase = em.find(Supplier.class, supplier.getId());
			if (supplierinDataBase != null) {
				em.remove(supplierinDataBase);
			}
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
	
	public Supplier loadById(Long id) {
		EntityManager em = getManager();
		Supplier supplier = null;
		try {
			em.getTransaction().begin();
			supplier = em.find(Supplier.class, id);
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			throw e;
		} finally {
			em.close();
		}
		return supplier;
	}

}
