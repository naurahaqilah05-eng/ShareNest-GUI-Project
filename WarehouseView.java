package com.ShareNest;

import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.geometry.Insets;

public class WarehouseView extends VBox {
    public WarehouseView() {
        setPadding(new Insets(20));
        setSpacing(10);
        Label title = new Label("Warehouse Inventory Status");
        ListView<String> list = new ListView<>();
        list.getItems().addAll("Storage Unit A - [Available]", "Clothes Rack B - [Rented]");
        getChildren().addAll(title, list);
    }
}