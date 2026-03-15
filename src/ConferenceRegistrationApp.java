/********************************************************************************************/
/* Programmed by :Sushil Acharya                                                            */
/* Assignment : Project 5                                                              */
/* Purpose: A JavaFx application that calculates the registration fees                      */
/****************************************************************************************** */
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class ConferenceRegistrationApp extends Application {

    // Constants for registration fees
    private final double GENERAL_FEE = 795.00;
    private final double STUDENT_FEE = 395.00;
    private final double DINNER_FEE = 50.00;

    // Lists to store workshop titles and prices
    private List<String> workshopTitles = new ArrayList<>();
    private List<Double> workshopPrices = new ArrayList<>();

    // UI components
    private TextField nameInput;
    private TextField emailInput;
    private RadioButton generalRegRadio;
    private RadioButton studentRegRadio;
    private CheckBox dinnerCheck;
    private ListView<String> workshopList;
    private Label costValue;
    private ToggleGroup regToggleGroup;

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Creating the root pane
        AnchorPane root = new AnchorPane();
        primaryStage.setTitle("Conference Registration");
        primaryStage.setScene(new Scene(root, 255, 525));
        primaryStage.show();

        // Initializing UI components and reading workshops from file
        createUIComponents(root);
        readWorkshopsFromFile();
    }

    public static void main(String[] args) {
        // Launching the JavaFX application
        launch(args);
    }

    // Method to create all UI components
    private void createUIComponents(AnchorPane root) {
        // Text field for name input
        nameInput = new TextField();
        nameInput.setLayoutX(13);
        nameInput.setLayoutY(48);
        nameInput.setPrefHeight(30);
        nameInput.setPrefWidth(230);
        root.getChildren().add(nameInput);

        // Label for name input field
        Label nameLabel = new Label("Enter your full name:");
        nameLabel.setLayoutX(14);
        nameLabel.setLayoutY(23);
        nameLabel.setFont(new Font(13));
        root.getChildren().add(nameLabel);

        // Text field for email input
        emailInput = new TextField();
        emailInput.setLayoutX(13);
        emailInput.setLayoutY(109);
        emailInput.setPrefHeight(30);
        emailInput.setPrefWidth(230);
        root.getChildren().add(emailInput);

        // Label for email input field
        Label emailLabel = new Label("Enter your email address:");
        emailLabel.setLayoutX(14);
        emailLabel.setLayoutY(86);
        emailLabel.setFont(new Font(13));
        root.getChildren().add(emailLabel);

        // Radio buttons for registration type
        generalRegRadio = new RadioButton("General Registration");
        generalRegRadio.setLayoutX(14);
        generalRegRadio.setLayoutY(161);
        generalRegRadio.setToggleGroup(getRegToggleGroup());
        generalRegRadio.setFont(new Font(13));
        root.getChildren().add(generalRegRadio);

        studentRegRadio = new RadioButton("Student Registration");
        studentRegRadio.setLayoutX(14);
        studentRegRadio.setLayoutY(194);
        studentRegRadio.setToggleGroup(getRegToggleGroup());
        studentRegRadio.setFont(new Font(13));
        root.getChildren().add(studentRegRadio);

        // Checkbox for dinner option
        dinnerCheck = new CheckBox("Opening Night Dinner");
        dinnerCheck.setLayoutX(55);
        dinnerCheck.setLayoutY(230);
        dinnerCheck.setFont(new Font(13));
        root.getChildren().add(dinnerCheck);

        // Label for workshop selection
        Label wsSelectionLabel = new Label("Select an Option Workshop");
        wsSelectionLabel.setLayoutX(14);
        wsSelectionLabel.setLayoutY(273);
        wsSelectionLabel.setFont(new Font(13));
        root.getChildren().add(wsSelectionLabel);

        // List view for workshop selection
        workshopList = new ListView<>();
        workshopList.setLayoutX(14);
        workshopList.setLayoutY(301);
        workshopList.setPrefHeight(95);
        workshopList.setPrefWidth(230);
        workshopList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE); // Set multiple selection mode
        root.getChildren().add(workshopList);

        // Label for total cost
        costValue = new Label("0.00");
        costValue.setLayoutX(128);
        costValue.setLayoutY(407);
        costValue.setFont(new Font(13));
        root.getChildren().add(costValue);

        // Label for cost label
        Label costLabel = new Label("Cost:");
        costLabel.setLayoutX(85);
        costLabel.setLayoutY(407);
        costLabel.setFont(new Font(13));
        root.getChildren().add(costLabel);

        // Button to calculate total cost
        Button calculateCost = new Button("Calculate Cost");
        calculateCost.setLayoutX(79);
        calculateCost.setLayoutY(438);
        calculateCost.setFont(new Font(13));
        calculateCost.setOnAction(event -> calculateTotal());
        root.getChildren().add(calculateCost);

        // Button to clear the form
        Button clearForm = new Button("Clear Form");
        clearForm.setLayoutX(89);
        clearForm.setLayoutY(474);
        clearForm.setFont(new Font(13));
        clearForm.setOnAction(event -> clear());
        root.getChildren().add(clearForm);
    }

    // Method to calculate total cost
    private void calculateTotal() {
        if (nameInput.getText().isEmpty()) {
            // Alert if name is not entered
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setHeaderText(null);
            alert.setContentText("Please enter your name.");
            alert.showAndWait();
            return;
        }

        double total = 0.0;

        // Adding registration fee based on the selected type
        if (studentRegRadio.isSelected()) {
            total += STUDENT_FEE;
        } else if (generalRegRadio.isSelected()) {
            total += GENERAL_FEE;
        } else {
            // Alert if registration type is not selected
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setHeaderText(null);
            alert.setContentText("Please select registration type.");
            alert.showAndWait();
            return;
        }

        // Adding dinner fee if selected
        if (dinnerCheck.isSelected()) {
            total += DINNER_FEE;
        }

        // Adding workshop fees
        ObservableList<String> selectedWorkshops = workshopList.getSelectionModel().getSelectedItems();
        for (String workshop : selectedWorkshops) {
            int index = workshopTitles.indexOf(workshop);
            total += workshopPrices.get(index);
        }

        // Updating the total cost label
        costValue.setText(String.format("%.2f", total));
    }

    // Method to clear all form fields
    private void clear() {
        nameInput.clear();
        emailInput.clear();
        generalRegRadio.setSelected(false);
        studentRegRadio.setSelected(false);
        dinnerCheck.setSelected(false);
        workshopList.getSelectionModel().clearSelection();
        costValue.setText("0.00");
    }

    // Method to read workshops from file
   private void readWorkshopsFromFile() {
    try (BufferedReader br = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("Workshops.txt")))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            workshopTitles.add(parts[0]);
            workshopPrices.add(Double.parseDouble(parts[1]));
        }
        // Adding workshops to the list view
        ObservableList<String> items = FXCollections.observableArrayList(workshopTitles);
        workshopList.setItems(items);
    } catch (IOException e) {
        System.err.println("Error reading workshops file: " + e.getMessage());
    }
}


    // Method to get or create the registration toggle group
    private ToggleGroup getRegToggleGroup() {
        if (regToggleGroup == null) {
            regToggleGroup = new ToggleGroup();
        }
        return regToggleGroup;
    }
}
