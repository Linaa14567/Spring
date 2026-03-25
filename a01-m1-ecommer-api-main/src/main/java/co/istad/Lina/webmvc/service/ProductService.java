package co.istad.Lina.webmvc.service;

import co.istad.Lina.webmvc.dto.CreateProductRequest;
import co.istad.Lina.webmvc.dto.ProductResponse;
import org.springframework.data.domain.Page;

public interface ProductService {

    // Define your logic here...

    Page<ProductResponse> getAll(int pageNumber, int pageSize);

    ProductResponse createNew(CreateProductRequest createProductRequest);

}
