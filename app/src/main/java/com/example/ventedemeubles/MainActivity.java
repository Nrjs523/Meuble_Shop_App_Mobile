// Déclaration du package (nom de l'application)
package com.example.ventedemeubles;

// Importation des classes nécessaires
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import java.util.*;

// Classe principale de l'activité
public class MainActivity extends AppCompatActivity {

    // Liste des produits disponibles
    List<Product> products = new ArrayList<>();

    // Liste des produits ajoutés au panier
    List<Product> cart = new ArrayList<>();

    // Méthode appelée au lancement de l'activité
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Lier l'activité au fichier XML activity_main.xml
        setContentView(R.layout.activity_main);

        // Récupération du RecyclerView depuis le layout
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        // Récupération du bouton panier (ImageView)
        ImageView cartBtn = findViewById(R.id.cartBtn);

        // Ajout des produits à la liste
        products.add(new Product("Canapé Luxe", 1300, R.drawable.canape));
        products.add(new Product("Table Moderne", 1500, R.drawable.table));
        products.add(new Product("Lit Confort", 700, R.drawable.lit));
        products.add(new Product("Armoire", 1900, R.drawable.armoire));
        products.add(new Product("Tapis", 600, R.drawable.tapis));
        products.add(new Product("Chaise", 300, R.drawable.chaise));
        products.add(new Product("Vase", 200, R.drawable.vase));

        // Définir l'affichage vertical des éléments du RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Lier l'adapter au RecyclerView
        recyclerView.setAdapter(new ProductAdapter(this, products, cart));

        // Action lors du clic sur l'icône panier
        cartBtn.setOnClickListener(v -> showCart());
    }

    // Méthode pour afficher le panier
    private void showCart() {

        // Vérifier si le panier est vide
        if (cart.isEmpty()) {
            // Afficher une alerte si le panier est vide
            new AlertDialog.Builder(this)
                    .setTitle("Mon Panier")
                    .setMessage("Votre panier est vide.\nAjoutez des meubles avant de commander.")
                    .setPositiveButton("OK", null)
                    .show();
            return; // Arrêter l'exécution
        }

        int total = 0; // Variable pour le total
        StringBuilder message = new StringBuilder(); // Texte du panier

        // Parcourir les produits du panier
        for (Product p : cart) {
            message.append("• ")
                    .append(p.getName())
                    .append(" - ")
                    .append(p.getPrice())
                    .append(" DT\n");

            // Ajouter le prix au total
            total += p.getPrice();
        }

        // Ajouter le total au message
        message.append("\nTotal : ").append(total).append(" DT");

        // Affichage du contenu du panier
        new AlertDialog.Builder(this)
                .setTitle(" Mon Panier")
                .setMessage(message.toString())

                // Bouton Commander
                .setPositiveButton("Commander", (dialog, which) -> {

                    // Vider le panier après la commande
                    cart.clear();

                    // Message de confirmation
                    new AlertDialog.Builder(this)
                            .setTitle("Commande réussie ")
                            .setMessage("Merci pour votre commande.\nNous vous contacterons bientôt.")
                            .setPositiveButton("OK", null)
                            .show();
                })

                // Bouton Annuler
                .setNegativeButton("Annuler", null)
                .show();
    }
}
