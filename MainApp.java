package com.ShareNest;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        TabPane tp = new TabPane();
        
        tp.getTabs().add(new Tab("Login", new LoginView()));
        tp.getTabs().add(new Tab("Owner", new OwnerDashboard()));
        tp.getTabs().add(new Tab("Warehouse", new WarehouseView()));
        tp.getTabs().add(new Tab("Billing", new BillingView()));

        primaryStage.setScene(new Scene(tp, 400, 350));
        primaryStage.setTitle("ShareNest Rental System");
        primaryStage.show();
    }
    public static void main(String[] args) { launch(args); }
}
