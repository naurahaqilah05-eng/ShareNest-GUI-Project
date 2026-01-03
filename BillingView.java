package com.ShareNest;

import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.geometry.Insets;

public class BillingView extends VBox {
    public BillingView() {
        setPadding(new Insets(20));
        setSpacing(10);
        Label title = new Label("Rental Bill & Commission (20%)");
        Label total = new Label("Total Rental: RM 150.00");
        Label commission = new Label("System Commission: RM 30.00");
        Button payBtn = new Button("Generate Invoice");
        
        payBtn.setOnAction(e -> title.setText("Invoice Generated Successfully!"));
        getChildren().addAll(title, total, commission, payBtn);
    }
}