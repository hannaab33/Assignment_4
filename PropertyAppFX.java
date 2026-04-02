package assignment4;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PropertyAppFX extends Application {

    // ONE shared management company (IMPORTANT)
    private ManagementCompany mc = new ManagementCompany("Campus Realty", "123-45-6789");

    @Override
    public void start(Stage stage) {

        // Input fields
        TextField nameField = new TextField();
        nameField.setPromptText("Property Name");

        TextField cityField = new TextField();
        cityField.setPromptText("City");

        TextField rentField = new TextField();
        rentField.setPromptText("Rent");

        TextField ownerField = new TextField();
        ownerField.setPromptText("Owner");

        // Output area
        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);

        // Buttons
        Button addButton = new Button("Add Property");
        Button showAllButton = new Button("Show All Properties");
        Button totalButton = new Button("Show Total Rent");

        // ADD PROPERTY
        addButton.setOnAction(e -> {
            try {
                String name = nameField.getText();
                String city = cityField.getText();
                double rent = Double.parseDouble(rentField.getText());
                String owner = ownerField.getText();

                Property p = new Property(name, city, rent, owner);
                int result = mc.addProperty(p);

                outputArea.appendText("Property added at index " + result + "\n");
                if (result == -1) {
                    outputArea.setText("Cannot add more properties (limit reached).");
                } else {
                    outputArea.setText("Property added at index " + result);
                }

                // Clear fields
                nameField.clear();
                cityField.clear();
                rentField.clear();
                ownerField.clear();

            } catch (Exception ex) {
                outputArea.setText("Invalid input. Please enter valid data.");
            }
        });

        // SHOW ALL PROPERTIES
        showAllButton.setOnAction(e -> {
            outputArea.setText(mc.toString());
           
        });

        // CALCULATE TOTAL RENT
        totalButton.setOnAction(e -> {
            String result = mc.toString();  // gets ALL properties + indexes
            result += "\nTotal Rent: $" + String.format("%.2f", mc.totalRent());  // adds total at bottom
            outputArea.setText(result);
        });

        // Layout
        VBox layout = new VBox(10);
        layout.getChildren().addAll(
                nameField, cityField, rentField, ownerField,
                addButton, showAllButton, totalButton,
                outputArea
        );

        Scene scene = new Scene(layout, 400, 400);
        stage.setTitle("Property Management");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}