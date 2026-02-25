package VelhariasLivros.SiteLivros.Model;

import jakarta.persistence.*;

import java.util.UUID;


@Entity
@Table(name = "books_table")
public class Livros {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;

    private String name;

    private double price;

    private int quantity;

    public Livros(){}

    public Livros(int id, String name, double price, int quantity){
        this.Id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }



    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public int getId() {
        return Id;
    }
}
