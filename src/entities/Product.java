package entities;

import Domain.InsufficientStockException;
import Domain.ValueInvadoException;
import contracts.StockContract;

import java.util.Objects;

public abstract class Product implements StockContract {
    private String code;
    private String name;
    private Double price;
    private Integer quantityStock;

    public Product(String code, String name, Double price, Integer quantityStock) {

        if (price == null || price < 0.0) {
            throw new ValueInvadoException("The price of the product cannot be negative");
        }

        if (code == null || code.isBlank()) {
            throw new ValueInvadoException("Product code is required.");
        }

        this.code = code;
        this.name = name;
        this.price = price;
        this.quantityStock = quantityStock;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        if (price == null || price < 0.0) {
            throw new ValueInvadoException("O preço não pode ser negativo ao ser alterado.");
        }
        this.price = price;
    }

    public Integer getQuantityStock() {
        return quantityStock;
    }

    public void setQuantityStock(Integer quantityStock) {
        this.quantityStock = quantityStock;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(code, product.code) && Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, name);
    }

    public void addStock(int addQuantity) {
        setQuantityStock(getQuantityStock() + addQuantity);
    }

    public void removeStock(int removeQuantity) {
        if (getQuantityStock() < removeQuantity) {
            throw new InsufficientStockException("the entered option cannot be " +
                    "continued because there is not enough quantity in " +
                    "stockthe entered option cannot be continued because " +
                    "there is not enough quantity in stock");
        }

        setQuantityStock(getQuantityStock() - removeQuantity);
    }

    public void showDetails() {};

}
