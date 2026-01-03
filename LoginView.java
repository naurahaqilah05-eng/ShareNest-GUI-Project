package com.ShareNest;

import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.geometry.Insets;

public class LoginView extends VBox {
    public LoginView() {
        setPadding(new Insets(20));
        setSpacing(10);
        Label label = new Label("User Verification System");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter Name (e.g. Batrisyia)");
        PasswordField icField = new PasswordField();
        icField.setPromptText("Enter IC Number");
        Button loginBtn = new Button("Verify User");
        Label result = new Label();

        loginBtn.setOnAction(e -> {
            // Logic interaction requirement
            if(!nameField.getText().isEmpty()) {
                result.setText("User " + nameField.getText() + " Verified!");
            }
        });
        getChildren().addAll(label, nameField, icField, loginBtn, result);
    }
}