package Food_delivery_system.repository;

import Food_delivery_system.model.Dish;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.lang.Long;
import java.lang.String;
import java.util.List;
import org.springframework.aot.generate.Generated;
import org.springframework.data.jpa.repository.aot.AotRepositoryFragmentSupport;
import org.springframework.data.jpa.repository.query.QueryEnhancerSelector;
import org.springframework.data.jpa.util.JpaAdapter;
import org.springframework.data.repository.core.support.RepositoryFactoryBeanSupport;

/**
 * AOT generated JPA repository implementation for {@link DishRepository}.
 */
@Generated
public class DishRepositoryImpl__AotRepository extends AotRepositoryFragmentSupport {
  private final RepositoryFactoryBeanSupport.FragmentCreationContext context;

  private final EntityManager entityManager;

  public DishRepositoryImpl__AotRepository(EntityManager entityManager,
      RepositoryFactoryBeanSupport.FragmentCreationContext context) {
    super(QueryEnhancerSelector.DEFAULT_SELECTOR, context);
    this.entityManager = entityManager;
    this.context = context;
  }

  /**
   * AOT generated implementation of {@link DishRepository#findByRestaurantId(java.lang.Long)}.
   */
  public List<Dish> findByRestaurantId(Long restaurantId) {
    String queryString = "SELECT d FROM Dish d WHERE d.restaurantId = :restaurantId";
    Query query = JpaAdapter.createQuery(this.entityManager, queryString);
    query.setParameter("restaurantId", restaurantId);

    return (List<Dish>) query.getResultList();
  }
}
