package csd214.app.services;

import csd214.app.entities.ProductEntity;
import csd214.app.entities.SaleLogEntity;
import csd214.app.repositories.ProductRepository;
import csd214.app.repositories.SaleLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class BookstoreService {
    private final ProductRepository productRepo;
    private final SaleLogRepository logRepo;
    private final DiscountService discountService;

    public BookstoreService(ProductRepository productRepo, SaleLogRepository logRepo, DiscountService discountService) {
        this.productRepo = productRepo;
        this.logRepo = logRepo;
        this.discountService = discountService;
    }

    @Transactional
    public void performSale(Long id) {
        ProductEntity item = productRepo.findById(id).orElse(null);
        if (item != null) {
            logRepo.save(new SaleLogEntity(item.getProductId(), item.getPrice()));
            System.out.println("Sale logged to Audit table for: " + item.getName());
        } else {
            System.out.println("Sale failed: Product ID " + id + " not found.");
        }
    }

    public void sellWithDiscount(Long id, double percent) {
        ProductEntity item = productRepo.findById(id).orElse(null);
        if (item != null) {
            double finalPrice = discountService.applyDiscount(item.getPrice(), percent);
            System.out.println("Final Discounted Price: $" + finalPrice);
            performSale(id);
        } else {
            System.out.println("Discount sale failed: Product ID " + id + " not found.");
        }
    }

    public List<ProductEntity> getAllProducts() {
        return productRepo.findAll();
    }

    public List<SaleLogEntity> getSaleHistory() {
        return logRepo.findAll();
    }
}