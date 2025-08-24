package com.shopping.pages;

import com.shopping.utility.Utility;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import java.util.HashMap;


public class ShoppingBasket extends Utility {

    private static final Logger log = LogManager.getLogger( ShoppingBasket.class);

    private  HashMap<String, Integer> items = new HashMap<>();

    private static final int APPLE_PRICE = 35;
    private static final int BANANA_PRICE = 20;
    private static final int MELON_PRICE = 50;
    private static final int LIME_PRICE = 15;

    public ShoppingBasket addItem(String item) {
        return addItem(item, 1);
    }

    public ShoppingBasket addItem(String item, int quantity) {
        items.put(item, items.getOrDefault(item, 0) + quantity);
        return this;
    }

    public ShoppingBasket removeItem(String item) {
        return removeItem(item, 1);
    }

    public ShoppingBasket removeItem(String item, int quantity) {
        int currentQuantity = items.getOrDefault(item, 0);
        if (currentQuantity <= quantity) {
            items.remove(item);
        } else {
            items.put(item, currentQuantity - quantity);
        }
        return this;
    }

    public ShoppingBasket clear() {
        items.clear();
        return this;
    }

    public int calculateTotalCost() {
        int total = 0;

        // Calculate cost for each item type
        total += calculateAppleCost();
        total += calculateBananaCost();
        total += calculateMelonCost();
        total += calculateLimeCost();

        return total;
    }

    private int calculateAppleCost() {
        int count = items.getOrDefault("Apple", 0);
        return count * APPLE_PRICE;
    }

    private int calculateBananaCost() {
        int count = items.getOrDefault("Banana", 0);
        return count * BANANA_PRICE;
    }

    private int calculateMelonCost() {
        int count = items.getOrDefault("Melon", 0);
        int pairs = count / 2;
        int remainder = count % 2;
        return (pairs + remainder) * MELON_PRICE;
    }

    private int calculateLimeCost() {
        int count = items.getOrDefault("Lime", 0);
        int setsOfThree = count / 3;
        int remainder = count % 3;
        return (setsOfThree * 2 * LIME_PRICE) + (remainder * LIME_PRICE);
    }

    // Utility method to get count of a specific item
    public int getItemCount(String item) {
        return items.getOrDefault(item, 0);
    }
}




