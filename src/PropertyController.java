import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PropertyController {
    @FXML private TextField propertyIdField, cityField, sizeField, bathroomsField, bedroomsField;
    @FXML private ComboBox<String> propertyTypeComboBox;
    @FXML private DatePicker datePicker;
    @FXML private CheckBox swimmingPoolCheckBox, garageCheckBox, petAllowedCheckBox;
    @FXML private Button registerButton, searchButton, deleteButton;
    @FXML private TableView<Property> propertyTableView;

    @FXML private TableColumn<Property, Integer> propertyIdColumn;
    @FXML private TableColumn<Property, String> propertyTypeColumn;
    @FXML private TableColumn<Property, String> cityColumn;
    @FXML private TableColumn<Property, Integer> sizeColumn;
    @FXML private TableColumn<Property, Integer> bathroomsColumn;
    @FXML private TableColumn<Property, Integer> bedroomsColumn;
    @FXML private TableColumn<Property, String> dateColumn;
    @FXML private TableColumn<Property, Boolean> swimmingPoolColumn;
    @FXML private TableColumn<Property, Boolean> garageColumn;
    @FXML private TableColumn<Property, Boolean> petAllowedColumn;

    @FXML
    public void initialize() {
        ObservableList<String> propertyTypes = FXCollections.observableArrayList("Condo", "TownHouse", "House");
        propertyTypeComboBox.setItems(propertyTypes);
        propertyTypeComboBox.setPromptText("Property Type");

        propertyIdColumn.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        propertyTypeColumn.setCellValueFactory(new PropertyValueFactory<>("propertyType"));
        cityColumn.setCellValueFactory(new PropertyValueFactory<>("city"));
        sizeColumn.setCellValueFactory(new PropertyValueFactory<>("propertySize"));
        bathroomsColumn.setCellValueFactory(new PropertyValueFactory<>("bathrooms"));
        bedroomsColumn.setCellValueFactory(new PropertyValueFactory<>("bedrooms"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("availableDate"));
        swimmingPoolColumn.setCellValueFactory(new PropertyValueFactory<>("swimmingPool"));
        garageColumn.setCellValueFactory(new PropertyValueFactory<>("garage"));
        petAllowedColumn.setCellValueFactory(new PropertyValueFactory<>("petAllowed"));

        populateGrid();
    }

    @FXML
    public void handleRegister() {
        try {

            if(validations()) {
                int propertyId = Integer.parseInt(propertyIdField.getText());
                String propertyType = propertyTypeComboBox.getValue();
                String city = cityField.getText();
                int size = Integer.parseInt(sizeField.getText());
                int bathrooms = Integer.parseInt(bathroomsField.getText());
                int bedrooms = Integer.parseInt(bedroomsField.getText());
                String date = datePicker.getValue() != null ? datePicker.getValue().toString() : null;
                boolean swimmingPool = swimmingPoolCheckBox.isSelected();
                boolean garage = garageCheckBox.isSelected();
                boolean petAllowed = petAllowedCheckBox.isSelected();

                if (DBUtil.propertyIdExists(propertyId)) {
                    showAlert("Property ID already exists! Please choose a different ID.", Alert.AlertType.ERROR);
                    return;
                }

                Property property = new Property(propertyId, propertyType, city, size, bathrooms, bedrooms, date, swimmingPool, garage, petAllowed);

                if (DBUtil.addProperty(property)) {
                    showAlert("Property registered successfully!", Alert.AlertType.INFORMATION);
                    populateGrid();
                    clearControls();
                }
            }

        } catch (NumberFormatException e) {
            showAlert("Invalid input! Please ensure all numeric fields are filled correctly.", Alert.AlertType.ERROR);
        }
    }

    private void populateGrid() {
        try {
            ResultSet rs = DBUtil.getAllProperties();
            ObservableList<Property> propertyList = FXCollections.observableArrayList();

            while (rs.next()) {
                Property property = new Property(
                        rs.getInt("property_id"),
                        rs.getString("property_type"),
                        rs.getString("city"),
                        rs.getInt("property_size"),
                        rs.getInt("bathrooms"),
                        rs.getInt("bedrooms"),
                        rs.getDate("available_date").toString(),
                        rs.getBoolean("swimming_pool"),
                        rs.getBoolean("garage"),
                        rs.getBoolean("pet_allowed")
                );
                propertyList.add(property);
            }

            propertyTableView.setItems(propertyList);
        } catch (SQLException e) {
            showAlert("Error occurred while fetching properties.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    public void handleSearch() {
        try {

            String size = sizeField.getText();
            String city = cityField.getText();
            String propertyType = propertyTypeComboBox.getValue();

            if(size.isEmpty() || city.isEmpty() || propertyType.isEmpty()) {
                showAlert("Please provide property type, city and size to search", Alert.AlertType.ERROR);
            } else {
                ResultSet rs = DBUtil.filterProperties(size, city, propertyType);
                ObservableList<Property> propertyList = FXCollections.observableArrayList();

                while (rs.next()) {
                    Property property = new Property(
                            rs.getInt("property_id"),
                            rs.getString("property_type"),
                            rs.getString("city"),
                            rs.getInt("property_size"),
                            rs.getInt("bathrooms"),
                            rs.getInt("bedrooms"),
                            rs.getDate("available_date").toString(),
                            rs.getBoolean("swimming_pool"),
                            rs.getBoolean("garage"),
                            rs.getBoolean("pet_allowed")
                    );
                    propertyList.add(property);
                }

                propertyTableView.setItems(propertyList);
            }

        } catch (SQLException e) {
            showAlert("Error occurred while fetching properties.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    public void handleDelete() {
        Property selectedProperty = propertyTableView.getSelectionModel().getSelectedItem();

        if (selectedProperty == null) {
            showAlert("Please select a property to delete.", Alert.AlertType.WARNING);
            return;
        }

        if (DBUtil.removeProperty(selectedProperty.getPropertyId())) {
            showAlert("Property deleted successfully!", Alert.AlertType.INFORMATION);
            populateGrid();
        } else {
            showAlert("Error occurred while deleting the property.", Alert.AlertType.ERROR);
        }
    }

    private boolean validations() {

        if(!validateNumericInput(propertyIdField.getText(), "Property ID")) {
            return false;
        }

        if (propertyTypeComboBox.getValue() == null || propertyTypeComboBox.getValue().isEmpty()) {
            showAlert("Please select a valid property type.", Alert.AlertType.ERROR);
            return false;
        }

        if (cityField.getText() == null || cityField.getText().isEmpty()) {
            showAlert("City cannot be empty.", Alert.AlertType.ERROR);
            return false;
        }

        if (datePicker.getValue() == null) {
            showAlert("Please select available date.", Alert.AlertType.ERROR);
            return false;
        }

        if(!validateNumericInput(sizeField.getText(), "Square Feet")) {
            return false;
        }

        if(!validateNumericInput(bathroomsField.getText(), "Number of Bathrooms")) {
            return false;
        }

        if(!validateNumericInput(bedroomsField.getText(), "Number of Bedrooms")) {
            return false;
        }

        return true;
    }

    private boolean validateNumericInput(String input, String fieldName) {
        try {
            int number = Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            showAlert(fieldName + " must be a valid number.", Alert.AlertType.ERROR);
            return false;
        }
    }

    private void showAlert(String message, Alert.AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setContentText(message);
        alert.show();
    }

    private void clearControls() {
        propertyIdField.clear();
        cityField.clear();
        sizeField.clear();
        bathroomsField.clear();
        bedroomsField.clear();

        propertyTypeComboBox.setValue(null);
        propertyTypeComboBox.setPromptText("Property Type");

        datePicker.setValue(null);

        swimmingPoolCheckBox.setSelected(false);
        garageCheckBox.setSelected(false);
        petAllowedCheckBox.setSelected(false);
    }
}
