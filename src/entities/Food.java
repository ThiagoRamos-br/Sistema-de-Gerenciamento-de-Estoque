package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Food extends Product{

    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private LocalDate validityDate;
    private String nutritionalInformation;

    public Food(String code, String name, Double price, Integer quantityStock, LocalDate validityDate, String nutritionalInformation) {
        super(code, name, price, quantityStock);
        this.validityDate = validityDate;
        this.nutritionalInformation = nutritionalInformation;
    }

    public String getNutritionalInformation() {
        return nutritionalInformation;
    }

    public void setNutritionalInformation(String nutritionalInformation) {
        this.nutritionalInformation = nutritionalInformation;
    }

    public LocalDate getValidityDate() {
        return validityDate;
    }

    public void setValidityDate(LocalDate validityDate) {
        this.validityDate = validityDate;
    }

    public void showDetails() {
        System.out.println("Code product: " + getCode());
        System.out.println("Name: " + getName());
        System.out.println("Validity Date: " + getValidityDate());
        System.out.println("Quantity in stock: " + getValidityDate());
    }

}
