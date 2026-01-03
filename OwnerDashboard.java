package com.ShareNest;

import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.geometry.Insets;

public class OwnerDashboard extends VBox {
    public OwnerDashboard() {
        setPadding(new Insets(20));
        setSpacing(10);
        Label title = new Label("Owner: Add Warehouse Item");
        TextField nameInput = new TextField();
        nameInput.setPromptText("Item Name");
        TextField priceInput = new TextField();
        priceInput.setPromptText("Price per Day");
        Button addBtn = new Button("Add Item");

        addBtn.setOnAction(e -> {
            System.out.println("Item " + nameInput.getText() + " added to System.");
            nameInput.clear(); priceInput.clear();
        });
        getChildren().addAll(title, nameInput, priceInput, addBtn);
    }
}