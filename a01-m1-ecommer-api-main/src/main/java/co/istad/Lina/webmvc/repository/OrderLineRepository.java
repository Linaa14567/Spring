package co.istad.Lina.webmvc.repository;

import co.istad.Lina.webmvc.domain.OrderLine;
import org.springframework.data.repository.CrudRepository;

public interface OrderLineRepository extends
        CrudRepository<OrderLine, Integer> {
}
