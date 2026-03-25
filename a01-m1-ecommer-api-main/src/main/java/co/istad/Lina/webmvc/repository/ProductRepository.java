package co.istad.Lina.webmvc.repository;

import co.istad.Lina.webmvc.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends
        JpaRepository<Product, String> {
}
