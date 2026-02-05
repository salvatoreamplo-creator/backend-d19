package salvoamplo.esercizi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Pizza {

    @Id
    @GeneratedValue
    private Long id;

    private String nome;
    private double prezzo;
    private int calorie;

    @ManyToMany
    private List<Topping> toppings = new ArrayList<>();

    public Pizza() {
    }

    public Pizza(String nome, double prezzo, int calorie) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.calorie = calorie;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
        this.calorie += topping.getCalorie();
        this.prezzo += topping.getPrezzo();
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome + " " +
                toppings.stream()
                        .map(Topping::getNome)
                        .toList() +
                " | Calorie: " + calorie +
                " | Prezzo: " + prezzo;
    }
}
