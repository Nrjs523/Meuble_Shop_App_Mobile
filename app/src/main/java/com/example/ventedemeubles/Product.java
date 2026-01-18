// Déclaration du package
package com.example.ventedemeubles;

// Classe Product : représente un meuble (produit) dans l'application
public class Product {

    // Nom du produit (ex: Canapé, Table, etc.)
    private String name;

    // Prix du produit
    private int price;

    // Image du produit (référence vers drawable)
    private int image;

    // Constructeur de la classe Product
    // Il permet de créer un objet Product avec un nom, un prix et une image
    public Product(String name, int price, int image) {
        this.name = name;     // Initialisation du nom
        this.price = price;   // Initialisation du prix
        this.image = image;   // Initialisation de l'image
    }

    // Méthode getter pour récupérer le nom du produit
    public String getName() {
        return name;
    }

    // Méthode getter pour récupérer le prix du produit
    public int getPrice() {
        return price;
    }

    // Méthode getter pour récupérer l'image du produit
    public int getImage() {
        return image;
    }
}
