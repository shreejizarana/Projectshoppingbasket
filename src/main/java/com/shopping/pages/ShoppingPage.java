package com.shopping.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ShoppingPage {


        private WebDriver driver;

        @FindBy(id = "item-select")
        private WebElement itemSelect;

        @FindBy(id = "quantity-input")
        private WebElement quantityInput;

        @FindBy(id = "add-to-basket")
        private WebElement addToBasketButton;

        @FindBy(id = "basket-items")
        private List<WebElement> basketItems;

        @FindBy(id = "total-cost")
        private WebElement totalCostElement;

        @FindBy(id = "clear-basket")
        private WebElement clearBasketButton;


        public void selectItem(String itemName) {
            Select itemDropdown = new Select (itemSelect);
            itemDropdown.selectByVisibleText(itemName);
        }

        public void setQuantity(int quantity) {
            quantityInput.clear();
            quantityInput.sendKeys(String.valueOf(quantity));
        }

        public void addToBasket() {
            addToBasketButton.click();
        }

        public void addItemToBasket(String itemName, int quantity) {
            selectItem(itemName);
            setQuantity(quantity);
            addToBasket();
        }

        public int getBasketItemCount() {
            return basketItems.size();
        }

        public int getTotalCost() {
            return Integer.parseInt(totalCostElement.getText().replace("£", "").replace("p", ""));
        }

        public void clearBasket() {
            clearBasketButton.click();
        }


    }

