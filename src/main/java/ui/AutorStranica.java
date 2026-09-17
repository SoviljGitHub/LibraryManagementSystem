package ui;

import javafx.application.Application;
import javafx.stage.Stage;

import model.Autor;
import service.AutorService;

import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import javafx.geometry.Pos;
import javafx.geometry.Insets;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.stage.FileChooser;

import java.io.File;
import java.sql.SQLException;


public class AutorStranica extends Application {

    @Override
    public void start(Stage stage) {

        stage.setTitle("Autor");
        stage.setHeight(800);
        stage.setWidth(1400);

     // Glavni kontejner
        StackPane root = new StackPane();
        
        StackPane okvirSlike = new StackPane();

        // Glavni VBox u kome se nalaze tabela i unos
        VBox sadrzajTabela = new VBox();

        // HBox za unos podataka i prikaz slike
        HBox unos = new HBox();
        unos.setAlignment(Pos.CENTER);
        unos.setSpacing(80);

        // Levi deo - naslov, ime, prezime i dugme za sliku
        VBox leviDeo = new VBox();
        leviDeo.setAlignment(Pos.CENTER_LEFT);
        leviDeo.setSpacing(15);

        // Desni deo - prikaz slike
        VBox desniDeo = new VBox();
        desniDeo.setAlignment(Pos.CENTER);

        // HBox za dugmad Dodaj, Izmeni i Obriši
        HBox dugmad = new HBox();
        dugmad.setAlignment(Pos.CENTER);
        dugmad.setSpacing(15);

        // Podešavanje glavnog sadržaja
        sadrzajTabela.setAlignment(Pos.TOP_CENTER);
        sadrzajTabela.setSpacing(15);


        // ==================== POZADINA ====================

        root.setStyle(
                "-fx-background-image: url('/images/pocetnaBibliotekar.png');" +
                "-fx-background-repeat: no-repeat;" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center;"
        );


        // ==================== NASLOV ====================

        Label naslov = new Label("Unesite autora");

        naslov.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-style: italic;"
        );

        VBox.setMargin(naslov, new Insets(150, 280, 0, 0));


        // ==================== IME ====================

        TextField ime = new TextField();

        ime.setPromptText("Ime");
        ime.setMaxWidth(280);
        ime.setPrefHeight(40);

        ime.setStyle(
                "-fx-background-color: #FFF8ED;" +
                "-fx-border-color: #C8A77A;" +
                "-fx-border-width: 1.5px;" +
                "-fx-border-radius: 10px;" +
                "-fx-background-radius: 10px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';"
        );


        // ==================== PREZIME ====================

        TextField prezime = new TextField();

        prezime.setPromptText("Prezime");
        prezime.setMaxWidth(280);
        prezime.setPrefHeight(40);

        prezime.setStyle(
                "-fx-background-color: #FFF8ED;" +
                "-fx-border-color: #C8A77A;" +
                "-fx-border-width: 1.5px;" +
                "-fx-border-radius: 10px;" +
                "-fx-background-radius: 10px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';"
        );


        // ==================== SLIKA ====================

        Button dugmeSlika = new Button("Izaberi sliku");
        
        dugmeSlika.setStyle(
                "-fx-background-color: #C8A77A;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
        );

        ImageView prikazSlike = new ImageView();

        prikazSlike.setFitWidth(180);
        prikazSlike.setFitHeight(145);
        prikazSlike.setPreserveRatio(false);
        prikazSlike.setTranslateY(-15);
        
        Image ramSlika = new Image(
                getClass().getResourceAsStream("/images/ramZaPisce.png")
        );

        ImageView prikazRama = new ImageView(ramSlika);

        prikazRama.setFitWidth(330);
        prikazRama.setFitHeight(330);
        prikazRama.setPreserveRatio(true);

        // Čuvamo putanju do izabrane slike
        String[] putanjaSlike = new String[1];


        // ==================== DUGME DODAJ ====================

        Button dugmeDodaj = new Button("Dodaj");

        dugmeDodaj.setPrefWidth(150);
        dugmeDodaj.setPrefHeight(50);

        dugmeDodaj.setStyle(
                "-fx-background-color: #C8A77A;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
        );

        dugmeDodaj.setOnMouseEntered(e -> {
            dugmeDodaj.setStyle(
                    "-fx-background-color: #B08D57;" +
                    "-fx-text-fill: #3E2F24;" +
                    "-fx-background-radius: 12px;" +
                    "-fx-font-size: 15px;" +
                    "-fx-font-family: 'Georgia';" +
                    "-fx-font-weight: bold;"
            );
        });

        dugmeDodaj.setOnMouseExited(e -> {
            dugmeDodaj.setStyle(
                    "-fx-background-color: #C8A77A;" +
                    "-fx-text-fill: #3E2F24;" +
                    "-fx-background-radius: 12px;" +
                    "-fx-font-size: 15px;" +
                    "-fx-font-family: 'Georgia';" +
                    "-fx-font-weight: bold;"
            );
        });


        // ==================== DUGME IZMENI ====================

        Button dugmeIzmeni = new Button("Izmeni");

        dugmeIzmeni.setPrefWidth(150);
        dugmeIzmeni.setPrefHeight(50);

        dugmeIzmeni.setStyle(
                "-fx-background-color: #C8A77A;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
        );

        dugmeIzmeni.setOnMouseEntered(e -> {
            dugmeIzmeni.setStyle(
                    "-fx-background-color: #B08D57;" +
                    "-fx-text-fill: #3E2F24;" +
                    "-fx-background-radius: 12px;" +
                    "-fx-font-size: 15px;" +
                    "-fx-font-family: 'Georgia';" +
                    "-fx-font-weight: bold;"
            );
        });

        dugmeIzmeni.setOnMouseExited(e -> {
            dugmeIzmeni.setStyle(
                    "-fx-background-color: #C8A77A;" +
                    "-fx-text-fill: #3E2F24;" +
                    "-fx-background-radius: 12px;" +
                    "-fx-font-size: 15px;" +
                    "-fx-font-family: 'Georgia';" +
                    "-fx-font-weight: bold;"
            );
        });


        // ==================== DUGME OBRIŠI ====================

        Button dugmeObrisi = new Button("Obriši");

        dugmeObrisi.setPrefWidth(150);
        dugmeObrisi.setPrefHeight(50);

        dugmeObrisi.setStyle(
                "-fx-background-color: #C8A77A;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
        );

        dugmeObrisi.setOnMouseEntered(e -> {
            dugmeObrisi.setStyle(
                    "-fx-background-color: #B08D57;" +
                    "-fx-text-fill: #3E2F24;" +
                    "-fx-background-radius: 12px;" +
                    "-fx-font-size: 15px;" +
                    "-fx-font-family: 'Georgia';" +
                    "-fx-font-weight: bold;"
            );
        });

        dugmeObrisi.setOnMouseExited(e -> {
            dugmeObrisi.setStyle(
                    "-fx-background-color: #C8A77A;" +
                    "-fx-text-fill: #3E2F24;" +
                    "-fx-background-radius: 12px;" +
                    "-fx-font-size: 15px;" +
                    "-fx-font-family: 'Georgia';" +
                    "-fx-font-weight: bold;"
            );
        });


        // ==================== TABELA ====================

        TableView<Autor> tabela = new TableView<>();

        // Lista autora koja se prikazuje u tabeli
        ObservableList<Autor> listaAutora =
                FXCollections.observableArrayList();

        tabela.setItems(listaAutora);

        // Visina redova
        tabela.setFixedCellSize(85);

        tabela.setMaxWidth(800);
        tabela.setPrefHeight(280);


        // Učitavanje postojećih autora iz baze
        try {

            listaAutora.addAll(
                    new AutorService().pronadjiSveAutore()
            );

        } catch (SQLException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Greška baze");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }


        // ==================== KOLONA SLIKA ====================

        TableColumn<Autor, String> kolonaSlika =
                new TableColumn<>("Slika");

        kolonaSlika.setCellValueFactory(
                new PropertyValueFactory<>("slika")
        );

        // Prikaz slike u tabeli
        kolonaSlika.setCellFactory(
                column -> new TableCell<Autor, String>() {

                    private final ImageView imageView =
                            new ImageView();

                    @Override
                    protected void updateItem(
                            String putanja,
                            boolean empty) {

                        super.updateItem(putanja, empty);

                        if (empty ||
                            putanja == null ||
                            putanja.isBlank()) {

                            setGraphic(null);

                        } else {

                            Image image = new Image(
                                    new File(putanja)
                                            .toURI()
                                            .toString(),
                                    70,
                                    70,
                                    true,
                                    true
                            );

                            imageView.setImage(image);

                            imageView.setFitWidth(70);
                            imageView.setFitHeight(70);
                            imageView.setPreserveRatio(true);

                            setGraphic(imageView);
                        }
                    }
                }
        );

        kolonaSlika.setPrefWidth(266);

        tabela.getColumns().add(kolonaSlika);


        // ==================== KOLONA IME ====================

        TableColumn<Autor, String> kolonaIme =
                new TableColumn<>("Ime");

        kolonaIme.setCellValueFactory(
                new PropertyValueFactory<>("ime")
        );

        kolonaIme.setPrefWidth(266);

        tabela.getColumns().add(kolonaIme);


        // ==================== KOLONA PREZIME ====================

        TableColumn<Autor, String> kolonaPrezime =
                new TableColumn<>("Prezime");

        kolonaPrezime.setCellValueFactory(
                new PropertyValueFactory<>("prezime")
        );

        kolonaPrezime.setPrefWidth(266);

        tabela.getColumns().add(kolonaPrezime);


        // ==================== STIL TABELE ====================

        tabela.setStyle(
                "-fx-background-color: #FFF8ED;" +
                "-fx-border-color: #C8A77A;" +
                "-fx-border-width: 2px;" +
                "-fx-background-radius: 10px;" +
                "-fx-border-radius: 10px;"
        );


        // ==================== DODAVANJE ELEMENATA ====================

     // ==================== LEVI I DESNI DEO ====================

     // Levi deo - unos podataka

        leviDeo.getChildren().add(naslov);
        leviDeo.getChildren().add(ime);
        leviDeo.getChildren().add(prezime);
        leviDeo.getChildren().add(dugmeSlika);


        // Desni deo - prikaz slike i rama

        okvirSlike.getChildren().add(prikazSlike);
        okvirSlike.getChildren().add(prikazRama);

        desniDeo.getChildren().add(okvirSlike);


        // Levi i desni deo postavljamo jedan pored drugog

        unos.getChildren().add(leviDeo);
        unos.getChildren().add(desniDeo);


        // ==================== DUGMAD ====================

        dugmad.getChildren().add(dugmeDodaj);
        dugmad.getChildren().add(dugmeIzmeni);
        dugmad.getChildren().add(dugmeObrisi);


        // ==================== GLAVNI SADRŽAJ ====================

        sadrzajTabela.getChildren().add(unos);
        sadrzajTabela.getChildren().add(tabela);
        sadrzajTabela.getChildren().add(dugmad);

        root.getChildren().add(sadrzajTabela);
        


        // ==================== IZBOR SLIKE ====================

        dugmeSlika.setOnAction(e -> {

            FileChooser fileChooser = new FileChooser();

            File fajl = fileChooser.showOpenDialog(stage);

            if (fajl != null) {

                // Čuvamo putanju slike
                putanjaSlike[0] =
                        fajl.getAbsolutePath();

                // Prikaz izabrane slike
                Image slika =
                        new Image(fajl.toURI().toString());

                prikazSlike.setImage(slika);
            }
        });


        // ==================== IZABIR AUTORA IZ TABELE ====================

        Autor[] izabraniAutor = new Autor[1];

        tabela.setOnMouseClicked(e -> {

            izabraniAutor[0] =
                    tabela.getSelectionModel()
                            .getSelectedItem();

            if (izabraniAutor[0] != null) {

                ime.setText(
                        izabraniAutor[0].getIme()
                );

                prezime.setText(
                        izabraniAutor[0].getPrezime()
                );

                putanjaSlike[0] =
                        izabraniAutor[0].getSlika();

                if (izabraniAutor[0].getSlika() != null &&
                    !izabraniAutor[0].getSlika().isBlank()) {

                    Image slika = new Image(
                            new File(
                                    izabraniAutor[0].getSlika()
                            ).toURI().toString()
                    );

                    prikazSlike.setImage(slika);
                }
            }
        });


        // ==================== DODAVANJE AUTORA ====================

        dugmeDodaj.setOnAction(e -> {

            String unosIme = ime.getText();
            String unosPrezime = prezime.getText();
            String unosSlika = putanjaSlike[0];

            Autor autor = new Autor(
                    unosIme,
                    unosPrezime,
                    unosSlika
            );

            AutorService service =
                    new AutorService();

            try {

                // Dodavanje autora u bazu
                service.dodajAutora(autor);

                // Osvežavanje tabele
                listaAutora.clear();
                listaAutora.addAll(
                        service.pronadjiSveAutore()
                );

                Alert alert =
                        new Alert(Alert.AlertType.INFORMATION);

                alert.setTitle("Dodavanje autora");
                alert.setHeaderText(null);
                alert.setContentText(
                        "Autor je uspešno dodat!"
                );

                alert.showAndWait();

            } catch (IllegalArgumentException e1) {

                Alert alert =
                        new Alert(Alert.AlertType.ERROR);

                alert.setTitle("Greška");
                alert.setHeaderText(null);
                alert.setContentText(e1.getMessage());
                alert.showAndWait();

            } catch (SQLException e2) {

                Alert alert =
                        new Alert(Alert.AlertType.ERROR);

                alert.setTitle("Greška baze");
                alert.setHeaderText(null);
                alert.setContentText(e2.getMessage());
                alert.showAndWait();
            }
        });


        // ==================== IZMENA AUTORA ====================

        dugmeIzmeni.setOnAction(e -> {

            // Provera da li je autor izabran
            if (izabraniAutor[0] == null) {

                Alert alert =
                        new Alert(Alert.AlertType.WARNING);

                alert.setTitle("Izmena autora");
                alert.setHeaderText(null);
                alert.setContentText(
                        "Prvo izaberite autora iz tabele."
                );

                alert.showAndWait();

                return;
            }

            // Menjamo podatke izabranog autora
            izabraniAutor[0].setIme(
                    ime.getText()
            );

            izabraniAutor[0].setPrezime(
                    prezime.getText()
            );

            izabraniAutor[0].setSlika(
                    putanjaSlike[0]
            );

            AutorService service =
                    new AutorService();

            try {

                // Izmena autora u bazi
                service.izmeniAutora(
                        izabraniAutor[0]
                );

                // Osvežavanje tabele
                listaAutora.clear();
                listaAutora.addAll(
                        service.pronadjiSveAutore()
                );

                Alert alert =
                        new Alert(Alert.AlertType.INFORMATION);

                alert.setTitle("Izmena autora");
                alert.setHeaderText(null);
                alert.setContentText(
                        "Autor je uspešno izmenjen!"
                );

                alert.showAndWait();

            } catch (SQLException e1) {

                Alert alert =
                        new Alert(Alert.AlertType.ERROR);

                alert.setTitle("Greška baze");
                alert.setHeaderText(null);
                alert.setContentText(e1.getMessage());
                alert.showAndWait();
            }
        });
        
     // ==================== BRISANJE AUTORA ====================

        dugmeObrisi.setOnAction(e -> {

            // Provera da li je autor izabran
            if (izabraniAutor[0] == null) {

                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Brisanje autora");
                alert.setHeaderText(null);
                alert.setContentText(
                        "Prvo izaberite autora iz tabele."
                );
                alert.showAndWait();

                return;
            }

            AutorService service = new AutorService();

            try {

                // Brisanje autora iz baze preko njegovog ID-a
                service.obrisiAutora(
                        izabraniAutor[0].getId()
                );

                // Osvežavanje tabele
                listaAutora.clear();
                listaAutora.addAll(
                        service.pronadjiSveAutore()
                );

                // Čistimo polja nakon brisanja
                ime.clear();
                prezime.clear();
                prikazSlike.setImage(null);
                putanjaSlike[0] = null;

                // Više nemamo izabranog autora
                izabraniAutor[0] = null;

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Brisanje autora");
                alert.setHeaderText(null);
                alert.setContentText(
                        "Autor je uspešno obrisan!"
                );
                alert.showAndWait();

            } catch (SQLException e1) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Greška baze");
                alert.setHeaderText(null);
                alert.setContentText(e1.getMessage());
                alert.showAndWait();
            }
        });


        // ==================== SCENA ====================

        Scene scene = new Scene(root, 1200, 600);

        stage.setScene(scene);

        // Učitavanje CSS-a
                scene.getStylesheets().add(
                        getClass()
                        .getResource("/table.css")
                        .toExternalForm()
                                );

        stage.show();
    }


    public static void main(String[] args) {

        launch(args);
    }
}