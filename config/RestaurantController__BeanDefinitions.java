package Food_delivery_system.config;

import Food_delivery_system.service.RestaurantService;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link RestaurantController}.
 */
@Generated
public class RestaurantController__BeanDefinitions {
  /**
   * Get the bean instance supplier for 'restaurantController'.
   */
  private static BeanInstanceSupplier<RestaurantController> getRestaurantControllerInstanceSupplier(
      ) {
    return BeanInstanceSupplier.<RestaurantController>forConstructor(RestaurantService.class)
            .withGenerator((registeredBean, args) -> new RestaurantController(args.get(0)));
  }

  /**
   * Get the bean definition for 'restaurantController'.
   */
  public static BeanDefinition getRestaurantControllerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(RestaurantController.class);
    beanDefinition.setInstanceSupplier(getRestaurantControllerInstanceSupplier());
    return beanDefinition;
  }
}
