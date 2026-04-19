package csd214.app.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class SaleLogEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productId;
    private double priceSoldAt;
    private LocalDateTime timestamp;

    public SaleLogEntity() {}

    public SaleLogEntity(String productId, double price) {
        this.productId = productId;
        this.priceSoldAt = price;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public double getPriceSoldAt() {
        return priceSoldAt;
    }

    public void setPriceSoldAt(double priceSoldAt) {
        this.priceSoldAt = priceSoldAt;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SaleLogEntity that = (SaleLogEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "SaleLogEntity{" +
                "id=" + id +
                ", productId='" + productId + '\'' +
                ", priceSoldAt=" + priceSoldAt +
                ", timestamp=" + timestamp +
                '}';
    }
}