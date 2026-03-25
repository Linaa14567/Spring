package co.istad.Lina.webmvc.repository;

import co.istad.Lina.webmvc.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends
        JpaRepository<Category, String> {
}
