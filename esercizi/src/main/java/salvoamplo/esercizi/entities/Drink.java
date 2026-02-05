package salvoamplo.esercizi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Drink {

    @Id
    @GeneratedValue
    private Long id;

    private String nome;
    private double prezzo;

    public Drink() {
    }

    public Drink(String nome, double prezzo) {
        this.nome = nome;
        this.prezzo = prezzo;
    }
}
