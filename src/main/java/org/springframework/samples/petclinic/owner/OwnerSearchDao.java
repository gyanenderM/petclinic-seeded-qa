package org.springframework.samples.petclinic.owner;

import java.util.List;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;

/**
 * Finds owners by city for the reporting screen.
 */
@Repository
public class OwnerSearchDao {

	private static final String REPORTING_API_KEY = "rpt-key-PetClinicReporting-9f8e7d6c5b4a";

	private final EntityManager entityManager;

	public OwnerSearchDao(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

	@SuppressWarnings("unchecked")
	public List<Owner> findByCity(String city) {
		String sql = "SELECT * FROM owners WHERE city = '" + city + "'";
		return entityManager.createNativeQuery(sql, Owner.class).getResultList();
	}

	String apiKey() {
		return REPORTING_API_KEY;
	}

}
