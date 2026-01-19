package com;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Graphic extends Application {

    protected TableView<DataPelanggan> table = new TableView<>();
    protected ObservableList<DataPelanggan> data = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {

        /* ================= TITLE ================= */
        Label title = new Label("PenssLaundry");
        title.setStyle("-fx-font-size:22px; -fx-font-weight:bold; -fx-text-fill:white;");

        /* ================= FORM INPUT ================= */
        TextField tfNama = new TextField();
        tfNama.setPromptText("Masukan Nama Pelanggan");

        TextField tfBerat = new TextField();
        tfBerat.setPromptText("Berat (kg)");

        ComboBox<String> cbLayanan = new ComboBox<>();
        cbLayanan.getItems().addAll("Reguler", "Express");
        cbLayanan.setValue("Reguler");

        Button btnSimpan = new Button("Hitung & Simpan");
        Button btnUpdate = new Button("Update Data");
        Button btnHapus = new Button("Hapus Data");

        btnSimpan.setMaxWidth(Double.MAX_VALUE);
        btnUpdate.setMaxWidth(Double.MAX_VALUE);
        btnHapus.setMaxWidth(Double.MAX_VALUE);

        btnSimpan.setStyle("-fx-background-color: #2563EB; -fx-text-fill:white;");
        btnUpdate.setStyle("-fx-background-color: #DBEAFE; -fx-text-fill:black;");
        btnHapus.setStyle("-fx-background-color: #E11D48; -fx-text-fill:white;");

        VBox form = new VBox(10,
                title,
                tfNama,
                tfBerat,
                cbLayanan,
                btnSimpan,
                btnUpdate,
                btnHapus
        );

        form.setPadding(new Insets(15));
        form.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        HBox.setHgrow(form, Priority.ALWAYS);

        form.setStyle("""
        -fx-background-color: #1E293B;
        -fx-background-radius: 0;
        """);

        /* ================= SEARCH ================= */
        TextField tfSearch = new TextField();
        tfSearch.setPromptText("Cari nama pelanggan");

        Button btnCari = new Button("Cari");
        btnCari.setStyle("-fx-background-color: #607D8B; -fx-text-fill:white;");

        HBox searchBox = new HBox(10, tfSearch, btnCari);

        /* ================= TABLE ================= */
        TableColumn<DataPelanggan, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        TableColumn<DataPelanggan, String> colLayanan = new TableColumn<>("Layanan");
        colLayanan.setCellValueFactory(new PropertyValueFactory<>("layanan"));

        TableColumn<DataPelanggan, Float> colBerat = new TableColumn<>("Berat");
        colBerat.setCellValueFactory(new PropertyValueFactory<>("berat"));

        TableColumn<DataPelanggan, Float> colTotal = new TableColumn<>("Total");
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));

        table.getColumns().add(colNama);
        table.getColumns().add(colLayanan);
        table.getColumns().add(colBerat);
        table.getColumns().add(colTotal);
        table.setPrefHeight(300);

        table.setItems(data);
        VBox tableBox = new VBox(10, searchBox, table);
        HBox.setHgrow(tableBox, Priority.ALWAYS);
        table.setMaxWidth(Double.MAX_VALUE);
        table.setMaxHeight(Double.MAX_VALUE);
        HBox.setHgrow(tableBox, Priority.ALWAYS);

        tableBox.setPadding(new Insets(15));
        tableBox.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        HBox.setHgrow(tableBox, Priority.ALWAYS);
        tableBox.setStyle("-fx-background-color: #F8FAFC; -fx-background-radius:0;");


        /* ================= ROOT ================= */
        HBox root = new HBox(0, form, tableBox);
        root.setPadding(Insets.EMPTY);

        Scene scene = new Scene(root, 820, 450);
        stage.setTitle("PenssLaundry");
        stage.setScene(scene);
        stage.show();


        /* ================= ACTION ================= */
        btnSimpan.setOnAction(e -> {
            float berat = Float.parseFloat(tfBerat.getText());
            float total = cbLayanan.getValue().equals("Express")
                    ? berat * 8000
                    : berat * 5000;

            DataPelanggan p = new DataPelanggan(
                    tfNama.getText(),
                    cbLayanan.getValue(),
                    berat,
                    total
            );

            // Cek duplikat
            if (isDuplicate(p)) {
                Alert a = new Alert(Alert.AlertType.WARNING);
                a.setTitle("Data Duplikat");
                a.setHeaderText(null);
                a.setContentText("Data pelanggan sudah ada!");
                a.showAndWait();
                return;
            }

            Pelanggan.insert(p);
            data.setAll(Pelanggan.getAll());
        });

        btnUpdate.setOnAction(e -> {
            DataPelanggan selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                return;
            }

            DataPelanggan p = new DataPelanggan(
                    tfNama.getText(),
                    cbLayanan.getValue(),
                    Float.parseFloat(tfBerat.getText()),
                    selected.getTotal()
            );

            Pelanggan.update(p, selected.getNama());
            data.setAll(Pelanggan.getAll());
        });

        btnHapus.setOnAction(e -> {
            DataPelanggan selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                return;
            }

            Pelanggan.delete(selected.getNama());
            data.setAll(Pelanggan.getAll());
        });

        btnCari.setOnAction(e -> {
            String keyword = tfSearch.getText().trim();
            data.clear();

            if (keyword.isEmpty()) {
                return;
            }

            for (DataPelanggan p : Pelanggan.getAll()) {
                if (p.getNama().equalsIgnoreCase(keyword)) {
                    data.add(p);
                }
            }
        });

        /* ================= AUTO FILL ================= */
        table.setOnMouseClicked(e -> {
            DataPelanggan p = table.getSelectionModel().getSelectedItem();
            if (p != null) {
                tfNama.setText(p.getNama());
                tfBerat.setText(String.valueOf(p.getBerat()));
                cbLayanan.setValue(p.getLayanan());
            }
        });

        /* ================= ANIMATION ================= */
        addHover(btnSimpan);
        addHover(btnUpdate);
        addHover(btnHapus);

        FadeTransition ft = new FadeTransition(Duration.millis(600), root);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();
    }

    /* ================= CEK DUPLIKAT ================= */
    private boolean isDuplicate(DataPelanggan baru) {
        for (DataPelanggan p : Pelanggan.getAll()) {
            if (p.getNama().equalsIgnoreCase(baru.getNama())
                    && p.getLayanan().equalsIgnoreCase(baru.getLayanan())
                    && p.getBerat() == baru.getBerat()) {
                return true;
            }
        }
        return false;
    }

    /* ================= HOVER EFFECT ================= */
    private void addHover(Button btn) {
        ScaleTransition in = new ScaleTransition(Duration.millis(150), btn);
        in.setToX(1.05);
        in.setToY(1.05);

        ScaleTransition out = new ScaleTransition(Duration.millis(150), btn);
        out.setToX(1);
        out.setToY(1);

        btn.setOnMouseEntered(e -> in.playFromStart());
        btn.setOnMouseExited(e -> out.playFromStart());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
