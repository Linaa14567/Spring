package co.istad.Lina.webmvc.repository;

import co.istad.Lina.webmvc.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends
        JpaRepository<Order, UUID> {
}
