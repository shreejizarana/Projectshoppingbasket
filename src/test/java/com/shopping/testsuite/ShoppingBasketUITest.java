package com.shopping.testsuite;

import com.shopping.pages.ShoppingPage;
import com.shopping.testbase.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ShoppingBasketUITest extends TestBase {

    private ShoppingPage shoppingPage;

    @Test
    public void testEmptyBasket() {
        Assert.assertEquals(shoppingPage.getTotalCost(), 0);
    }

    @Test
    public void testAddSingleApple() {
        shoppingPage.addItemToBasket("Apple", 1);
        Assert.assertEquals(shoppingPage.getTotalCost(), 35);
    }

    @Test
    public void testAddMultipleApples() {
        shoppingPage.addItemToBasket("Apple", 2);
        Assert.assertEquals(shoppingPage.getTotalCost(), 70);
    }

    @Test
    public void testMelonBuyOneGetOneFree() {
        shoppingPage.addItemToBasket("Melon", 2);
        Assert.assertEquals(shoppingPage.getTotalCost(), 50);
    }

    @Test
    public void testLimeThreeForTwo() {
        shoppingPage.addItemToBasket("Lime", 3);
        Assert.assertEquals(shoppingPage.getTotalCost(), 30);
    }

    @Test
    public void testMixedItems() {
        shoppingPage.addItemToBasket("Apple", 2);
        shoppingPage.addItemToBasket("Banana", 1);
        shoppingPage.addItemToBasket("Melon", 2);
        shoppingPage.addItemToBasket("Lime", 4);

        int expectedTotal = (2 * 35) + (1 * 20) + (50) + (45);
        Assert.assertEquals(shoppingPage.getTotalCost(), expectedTotal);
    }

    @Test
    public void testClearBasket() {
        shoppingPage.addItemToBasket("Apple", 2);
        shoppingPage.clearBasket();
        Assert.assertEquals(shoppingPage.getTotalCost(), 0);
    }
}
