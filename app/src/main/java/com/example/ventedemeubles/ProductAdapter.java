// Déclaration du package
package com.example.ventedemeubles;

// Importations nécessaires
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

// Adapter du RecyclerView pour afficher les produits
public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    // Contexte de l'application (Activity)
    Context context;

    // Liste des produits à afficher
    List<Product> products;

    // Liste représentant le panier
    List<Product> cart;

    // Constructeur de l'adapter
    public ProductAdapter(Context context, List<Product> products, List<Product> cart) {
        this.context = context;
        this.products = products;
        this.cart = cart;
    }

    // Création d'une nouvelle vue pour chaque élément du RecyclerView
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        // Charger le layout item_product.xml
        View v = LayoutInflater.from(context)
                .inflate(R.layout.item_product, parent, false);

        // Retourner un ViewHolder contenant cette vue
        return new ViewHolder(v);
    }

    // Remplir les données pour chaque élément affiché
    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {

        // Récupérer le produit selon sa position
        Product p = products.get(position);

        // Affichage du nom du produit
        h.name.setText(p.getName());

        // Affichage du prix avec la devise
        h.price.setText(p.getPrice() + " DT");

        // Affichage de l'image du produit
        h.image.setImageResource(p.getImage());

        // Action lors du clic sur le bouton "Ajouter au panier"
        h.addCart.setOnClickListener(v -> {

            // Ajouter le produit au panier
            cart.add(p);

            // Afficher un message de confirmation
            Toast.makeText(context,
                    "Ajouté au panier 🛒",
                    Toast.LENGTH_SHORT).show();
        });
    }

    // Nombre total d'éléments à afficher
    @Override
    public int getItemCount() {
        return products.size();
    }

    // Classe ViewHolder : contient les composants graphiques d'un item
    class ViewHolder extends RecyclerView.ViewHolder {

        // Composants de l'interface
        TextView name, price;
        ImageView image;
        Button addCart;

        // Constructeur du ViewHolder
        ViewHolder(View v) {
            super(v);

            // Liaison avec les éléments du layout item_product.xml
            name = v.findViewById(R.id.name);
            price = v.findViewById(R.id.price);
            image = v.findViewById(R.id.img);
            addCart = v.findViewById(R.id.addCart);
        }
    }
}
