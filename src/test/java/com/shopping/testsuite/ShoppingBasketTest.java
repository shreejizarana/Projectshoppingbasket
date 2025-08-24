package com.shopping.testsuite;

import com.shopping.pages.ShoppingBasket;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShoppingBasketTest {
    private ShoppingBasket basket;

    @BeforeMethod
    public void setUp() {
        basket = new ShoppingBasket ();
    }

    @Test
    public void testEmptyBasket() {
        Assert.assertEquals(basket.calculateTotalCost(), 0);
    }

    @Test
    public void testSingleApple() {
        basket.addItem("Apple");
        Assert.assertEquals(basket.calculateTotalCost(), 35);
    }

    @Test
    public void testMultipleApples() {
        basket.addItem("Apple", 2);
        Assert.assertEquals(basket.calculateTotalCost(), 70);
    }

    @Test
    public void testSingleBanana() {
        basket.addItem("Banana");
        Assert.assertEquals(basket.calculateTotalCost(), 20);
    }

    @Test
    public void testMultipleBananas() {
        basket.addItem("Banana", 2);
        Assert.assertEquals(basket.calculateTotalCost(), 40);
    }

    @Test
    public void testSingleMelon() {
        basket.addItem("Melon");
        Assert.assertEquals(basket.calculateTotalCost(), 50);
    }

    @Test
    public void testTwoMelons() {
        basket.addItem("Melon", 2);
        Assert.assertEquals(basket.calculateTotalCost(), 50);
    }

    @Test
    public void testThreeMelons() {
        basket.addItem("Melon", 3);
        Assert.assertEquals(basket.calculateTotalCost(), 100);
    }

    @Test
    public void testSingleLime() {
        basket.addItem("Lime");
        Assert.assertEquals(basket.calculateTotalCost(), 15);
    }

    @Test
    public void testTwoLimes() {
        basket.addItem("Lime", 2);
        Assert.assertEquals(basket.calculateTotalCost(), 30);
    }

    @Test
    public void testThreeLimes() {
        basket.addItem("Lime", 3);
        Assert.assertEquals(basket.calculateTotalCost(), 30);
    }

    @Test
    public void testFourLimes() {
        basket.addItem("Lime", 4);
        Assert.assertEquals(basket.calculateTotalCost(), 45);
    }

    @Test
    public void testMixedItems() {
        basket.addItem("Apple")
                .addItem("Banana")
                .addItem("Melon")
                .addItem("Lime");
        Assert.assertEquals(basket.calculateTotalCost(), 35 + 20 + 50 + 15);
    }

    @Test
    public void testComplexMixedItems() {
        basket.addItem("Apple", 2)
                .addItem("Banana", 2)
                .addItem("Melon", 3)
                .addItem("Lime", 4);
        int expected = (2 * 35) + (2 * 20) + (100) + (45);
        Assert.assertEquals(basket.calculateTotalCost(), expected);
    }

    @Test
    public void testRemoveItems() {
        basket.addItem("Apple", 3)
                .removeItem("Apple", 1);
        Assert.assertEquals(basket.calculateTotalCost(), 70);
    }

    @Test
    public void testClearBasket() {
        basket.addItem("Apple", 2)
                .addItem("Banana", 3)
                .clear();
        Assert.assertEquals(basket.calculateTotalCost(), 0);
    }

    @Test
    public void testUnknownItemsIgnored() {
        basket.addItem("Apple")
                .addItem("Pear");
        Assert.assertEquals(basket.calculateTotalCost(), 35);
    }

    @Test
    public void testGetItemCount() {
        basket.addItem("Apple", 3)
                .addItem("Banana", 2);
        Assert.assertEquals(basket.getItemCount("Apple"), 3);
        Assert.assertEquals(basket.getItemCount("Banana"), 2);
        Assert.assertEquals(basket.getItemCount("Melon"), 0);
    }
}
