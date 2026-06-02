package com.re.bt01.service;

import com.re.bt01.entity.Product;
import com.re.bt01.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public void stockIn(String sku, Integer quantity, String username, String role) {
        int updated = productRepository.stockIn(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm có SKU: " + sku);
        }
    }

    public void stockOut(String sku, Integer quantity, String username, String role) {
        int updated = productRepository.stockOut(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Xuất kho thất bại: SKU không tồn tại hoặc số lượng tồn không đủ");
        }
    }

    public String inspectInventory(String username, String role) {
        List<Product> products = productRepository.findAll();

        int totalQuantity = products.stream()
                .mapToInt(Product::getQuantity)
                .sum();

        double totalValue = products.stream()
                .mapToDouble(p -> p.getQuantity() * p.getPrice())
                .sum();

        return "Tổng số lượng: " + totalQuantity + ", Tổng giá trị kho: " + totalValue;
    }

    public void deleteProduct(Long id, String username, String role) {
        productRepository.deleteById(id);
    }
}
