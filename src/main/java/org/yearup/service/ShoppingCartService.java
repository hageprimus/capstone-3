package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ShoppingCartService {
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService) {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId) {
        //Make new shopping cart
        ShoppingCart newCart = new ShoppingCart();

        //Retrieve list of items in the table by user
        List<CartItem> itemList = shoppingCartRepository.findByUserId(userId);

        //If that list is not empty, create new cart items from the table items
        if (!itemList.isEmpty()) {
            for (CartItem c : itemList) {
                ShoppingCartItem item = new ShoppingCartItem();
                item.setProduct(productService.getById(c.getProductId()));
                item.setQuantity(c.getQuantity());
                newCart.add(item);
            }
        }
        return newCart;
    }

    public ShoppingCart update(int userId, int productId, int quantity, boolean overrideQuantity) {
        //Retrieve user's cart
        ShoppingCart cart = getByUserId(userId);

        //Check if the item we want to update is in our cart already; otherwise, add it
        ShoppingCartItem item = cart.contains(productId) ? cart.get(productId) : new ShoppingCartItem();
        item.setProduct(productService.getById(productId));
        item.setQuantity((overrideQuantity ? 0 : item.getQuantity()) + quantity);
        cart.add(item);

        //Update the database
        CartItem table = shoppingCartRepository.findByUserIdAndProductId(userId, productId).orElse(new CartItem());
        table.setUserId(userId);
        table.setProductId(item.getProductId());
        table.setQuantity(item.getQuantity());
        shoppingCartRepository.save(table);

        //Return the cart
        return cart;
    }

    public ShoppingCart delete(int userId) {
        //Retrieve user's cart
        ShoppingCart cart = getByUserId(userId);

        //Clear the cart's hash map by setting it to an empty one
        Map<Integer, ShoppingCartItem> empty = new HashMap<>();
        cart.setItems(empty);

        //Delete all entries in the database with the corresponding user id
        shoppingCartRepository.deleteAllByUserId(userId);

        //Return empty cart
        return cart;
    }
}
