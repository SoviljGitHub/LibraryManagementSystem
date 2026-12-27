package ui;

import java.sql.SQLException;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import model.Autor;
import model.Knjiga;
import service.KnjigaService;
import service.AutorService;

import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import java.util.Comparator;

import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;

import javafx.geometry.Pos;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class KnjigaStranica extends Application {
	
	public void start(Stage stage) {
		
	stage.setTitle("Knjiga");
	stage.setHeight(800);
	stage.setWidth(1400);
		
		
	StackPane root = new StackPane();
		
	VBox sadrzaj = new VBox();
	sadrzaj.setAlignment(Pos.CENTER);
	sadrzaj.setSpacing(20);
		
	HBox unos = new HBox();
        unos.setAlignment(Pos.CENTER);
        unos.setSpacing(80);
        unos.setTranslateY(-100);
        
        VBox leviDeo = new VBox();
        leviDeo.setAlignment(Pos.CENTER_LEFT);
        leviDeo.setSpacing(15);
        
        VBox desniDeo = new VBox();
        desniDeo.setAlignment(Pos.CENTER_RIGHT);
        desniDeo.setSpacing(15);
        
        HBox dugmad = new HBox();
        dugmad.setAlignment(Pos.CENTER);
        dugmad.setSpacing(80);

        HBox alati = new HBox();
        alati.setAlignment(Pos.CENTER);
        alati.setSpacing(15);
		
		
        root.setStyle(
                "-fx-background-image: url('/images/pocetnaBibliotekar.png');" +
                "-fx-background-repeat: no-repeat;" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center;"
        );
        
        
        Label naslov = new Label("Unesite knjigu");
        
        naslov.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-style: italic;"
        );
        
        
        
        TextField naziv = new TextField();
        naziv.setPromptText("Naziv");
        naziv.setMaxWidth(280);
        naziv.setPrefHeight(40);
        
        naziv.setStyle(
                "-fx-background-color: #FFF8ED;" +
                "-fx-border-color: #C8A77A;" +
                "-fx-border-width: 1.5px;" +
                "-fx-border-radius: 10px;" +
                "-fx-background-radius: 10px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';"
        );
        
        ComboBox<Autor> autor = new ComboBox<>();

        autor.setPromptText("Izaberite autora");

        autor.setPrefWidth(280);
        autor.setPrefHeight(40);


        // Učitavanje autora iz baze

        AutorService autorService = new AutorService();

        try {

            autor.getItems().addAll(
                autorService.pronadjiSveAutore()
            );

        } catch (SQLException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Greška baze");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());

            alert.showAndWait();
        }


        // Određujemo šta će korisnik videti u ComboBox-u

        autor.setConverter(new StringConverter<Autor>() {

            @Override
            public String toString(Autor autor) {

                if (autor == null) {
                    return "";
                }

                return autor.getIme() + " " + autor.getPrezime();
            }


            @Override
            public Autor fromString(String string) {

                return null;
            }
        });
        
        autor.setStyle(
                "-fx-background-color: #FFF8ED;" +
                "-fx-border-color: #C8A77A;" +
                "-fx-border-width: 1.5px;" +
                "-fx-border-radius: 10px;" +
                "-fx-background-radius: 10px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';"
        );
        
        Spinner<Integer> brojPrimeraka = new Spinner<> (1,100,1);
        
        brojPrimeraka.setPromptText("Naziv");
        brojPrimeraka.setMaxWidth(280);
        brojPrimeraka.setPrefHeight(40);

        brojPrimeraka.setStyle(
                "-fx-background-color: #FFF8ED;" +
                "-fx-border-color: #C8A77A;" +
                "-fx-border-width: 1.5px;" +
                "-fx-border-radius: 10px;" +
                "-fx-background-radius: 10px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';"
        );
        
        TextArea opis = new TextArea();
        opis.setPromptText("Unesite opis knjige...");
        opis.setPrefWidth(280);
        opis.setPrefHeight(120);
        
        opis.setStyle(
                "-fx-background-color: #FFF8ED;" +
                "-fx-border-color: #C8A77A;" +
                "-fx-border-width: 1.5px;" +
                "-fx-border-radius: 10px;" +
                "-fx-background-radius: 10px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';"
        );
        
        ComboBox<Integer> godinaStampe = new ComboBox<>();

        for (int godina = 2025; godina >= 1900; godina--) {
            godinaStampe.getItems().add(godina);
        }

        godinaStampe.setPromptText("Godina štampe");
        godinaStampe.setPrefWidth(280);
        godinaStampe.setPrefHeight(40);
        
        godinaStampe.setStyle(
                "-fx-background-color: #FFF8ED;" +
                "-fx-border-color: #C8A77A;" +
                "-fx-border-width: 1.5px;" +
                "-fx-border-radius: 10px;" +
                "-fx-background-radius: 10px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';"
        );
        
        TextField kategorija = new TextField();

        kategorija.setPromptText("Kategorija");
        kategorija.setMaxWidth(280);
        kategorija.setPrefHeight(40);

        kategorija.setStyle(
                "-fx-background-color: #FFF8ED;" +
                "-fx-border-color: #C8A77A;" +
                "-fx-border-width: 1.5px;" +
                "-fx-border-radius: 10px;" +
                "-fx-background-radius: 10px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';"
        );
        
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

        TextField pretraga = new TextField();
        pretraga.setPromptText("Pretražite knjigu...");
        pretraga.setPrefWidth(280);
        pretraga.setPrefHeight(40);

        ComboBox<String> filterKategorija = new ComboBox<>();
        filterKategorija.setPromptText("Kategorija");
        filterKategorija.setPrefWidth(200);
        filterKategorija.setPrefHeight(40);

        ComboBox<String> sortiranje = new ComboBox<>();
        sortiranje.setPromptText("Sortiraj");
        sortiranje.setPrefWidth(200);
        sortiranje.setPrefHeight(40);

        sortiranje.getItems().addAll(
                "Naziv A-Z",
                "Naziv Z-A",
                "Godina štampe ↑",
                "Godina štampe ↓"
        );
        
        // ==================== TABELA ====================

// ==================== TABELA ====================

TableView<Knjiga> tabela = new TableView<>();

ObservableList<Knjiga> listaKnjiga =
        FXCollections.observableArrayList();

// Učitavanje postojećih knjiga iz baze
try {

    listaKnjiga.addAll(
            new KnjigaService().pronadjiSveKnjige()
    );

} catch (SQLException e) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Greška baze");
    alert.setHeaderText(null);
    alert.setContentText(e.getMessage());
    alert.showAndWait();
}


        // ==================== FILTER ====================

        FilteredList<Knjiga> filtriraneKnjige =
                new FilteredList<>(listaKnjiga, p -> true);


        // ==================== SORTIRANJE ====================

        SortedList<Knjiga> sortiraneKnjige =
                new SortedList<>(filtriraneKnjige);


        // Tabela sada prikazuje sortirane/filtrirane knjige
        tabela.setItems(sortiraneKnjige);


        tabela.setFixedCellSize(85);

        tabela.setMaxWidth(800);
        tabela.setPrefHeight(280);

        // ==================== KOLONA NAZIV ====================
        TableColumn <Knjiga, String> kolonaNaziv = 
                new TableColumn<>("Naziv");

        kolonaNaziv.setCellValueFactory(
                new PropertyValueFactory<>("naziv")
        );

        kolonaNaziv.setPrefWidth(125);

        tabela.getColumns().add(kolonaNaziv);

          // ==================== KOLONA Autor ====================

          TableColumn <Knjiga,Autor> kolonaAutor = 
                new TableColumn<>("Autor");

           kolonaAutor.setCellValueFactory(
                new PropertyValueFactory<>("autor")
           );

           kolonaAutor.setPrefWidth(125);

           tabela.getColumns().add(kolonaAutor);

        // ==================== KOLONA Broj primeraka ====================

             TableColumn <Knjiga, Integer> kolonaBrojPrimeraka = 
                new TableColumn<>("Broj primeraka");

             kolonaBrojPrimeraka.setCellValueFactory(
                new PropertyValueFactory<>("brojPrimeraka")
             );

             kolonaBrojPrimeraka.setPrefWidth(125);

             tabela.getColumns().add(kolonaBrojPrimeraka);

         // ==================== KOLONA opis ====================

             TableColumn <Knjiga, String> kolonaOpis = 
                new TableColumn<>("Opis");

             kolonaOpis.setCellValueFactory(
                new PropertyValueFactory<>("opis")
             );

             kolonaOpis.setPrefWidth(125);

             tabela.getColumns().add(kolonaOpis);

        // ==================== KOLONA godinaStampe ====================

             TableColumn <Knjiga, Integer> kolonaGodinaStampe = 
                new TableColumn<>("Godina štampe");

                kolonaGodinaStampe.setCellValueFactory(
                        new PropertyValueFactory<>("godinaStampe")
                );

                kolonaGodinaStampe.setPrefWidth(125);

                tabela.getColumns().add(kolonaGodinaStampe);

        // ==================== KOLONA kategorija ====================

             TableColumn <Knjiga, String> kolonaKategorija = 
                new TableColumn<>("Kategorija");

                kolonaKategorija.setCellValueFactory(
                        new PropertyValueFactory<>("kategorija")
                );

                kolonaKategorija.setPrefWidth(125);

                tabela.getColumns().add(kolonaKategorija);

         // ==================== IZABIR AUTORA IZ TABELE ====================

                Knjiga[] izabranaKnjiga = new Knjiga[1];

                tabela.setOnMouseClicked(e -> {

                 izabranaKnjiga[0] =
                        tabela.getSelectionModel().getSelectedItem();

                if (izabranaKnjiga[0] != null) {

        naziv.setText(
                izabranaKnjiga[0].getNaziv()
        );

        autor.setValue(
                izabranaKnjiga[0].getAutor()
        );

        brojPrimeraka.getValueFactory().setValue(
                izabranaKnjiga[0].getBrojPrimeraka()
        );

        opis.setText(
                izabranaKnjiga[0].getOpis()
        );

        godinaStampe.setValue(
                izabranaKnjiga[0].getGodinaStampe()
        );

        kategorija.setText(
                izabranaKnjiga[0].getKategorija()
        );
    }
});

KnjigaService knjigaService = new KnjigaService();

         // ==================== DODAVANJE KNJIGE ====================

         dugmeDodaj.setOnAction(e -> {

    String unosNaziv = naziv.getText();
    Autor unosAutor = autor.getValue();
    Integer unosBrojPrimeraka = brojPrimeraka.getValue();
    String unosOpis = opis.getText();
    Integer unosGodinaStampe = godinaStampe.getValue();
    String unosKategorija = kategorija.getText();

    if (unosGodinaStampe == null) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Greška");
        alert.setHeaderText(null);
        alert.setContentText("Izaberite godinu štampe.");
        alert.showAndWait();

        return;
    }

    Knjiga knjiga = new Knjiga(
        unosNaziv,
        unosAutor,
        unosBrojPrimeraka,
        unosOpis,
        unosGodinaStampe,
        unosKategorija
    );


    try {
   knjigaService.dodajKnjigu(knjiga);

   listaKnjiga.clear();
   listaKnjiga.addAll(
        knjigaService.pronadjiSveKnjige()
   );

   Alert alert = new Alert(Alert.AlertType.INFORMATION);

   alert.setTitle("Dodavanje knjige");
   alert.setHeaderText(null);
   alert.setContentText(
        "Knjiga je uspešno dodata!"     
   );

   alert.showAndWait();
 
  } catch (IllegalArgumentException e1) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Greška");
        alert.setHeaderText(null);
        alert.setContentText(e1.getMessage());
        alert.showAndWait();

   } catch (SQLException e2) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Greška baze");
        alert.setHeaderText(null);
        alert.setContentText(e2.getMessage());
        alert.showAndWait();
     }

  });

  // ==================== IZMENA KNJIGE ====================

  dugmeIzmeni.setOnAction(e -> {

    if (izabranaKnjiga[0] == null) {

        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Izmena knjige");
        alert.setHeaderText(null);
        alert.setContentText(
                "Prvo izaberite knjigu iz tabele."
        );
        alert.showAndWait();

        return;
    }

    izabranaKnjiga[0].setNaziv(naziv.getText());
    izabranaKnjiga[0].setAutor(autor.getValue());
    izabranaKnjiga[0].setBrojPrimeraka(
            brojPrimeraka.getValue()
    );
    izabranaKnjiga[0].setOpis(opis.getText());
    izabranaKnjiga[0].setGodinaStampe(
            godinaStampe.getValue()
    );
    izabranaKnjiga[0].setKategorija(
            kategorija.getText()
    );

    try {

        knjigaService.izmeniKnjigu(izabranaKnjiga[0]);

        listaKnjiga.clear();
        listaKnjiga.addAll(
                knjigaService.pronadjiSveKnjige()
        );

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Izmena knjige");
        alert.setHeaderText(null);
        alert.setContentText(
                "Knjiga je uspešno izmenjena!"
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

for (Knjiga knjiga : listaKnjiga) {

    String kategorijaKnjige = knjiga.getKategorija();

    if (kategorijaKnjige != null &&
        !kategorijaKnjige.isBlank() &&
        !filterKategorija.getItems().contains(kategorijaKnjige)) {

        filterKategorija.getItems().add(kategorijaKnjige);
    }
}

// FilteredList<Knjiga> filtriraneKnjige =
        new FilteredList<>(listaKnjiga, p -> true);


pretraga.textProperty().addListener(
        (observable, oldValue, newValue) -> {

    filtriraneKnjige.setPredicate(knjiga -> {

        String tekst =
                newValue.toLowerCase().trim();

        boolean pretragaOdgovara =
                tekst.isEmpty()
                ||
                knjiga.getNaziv()
                        .toLowerCase()
                        .contains(tekst)
                ||
                knjiga.getAutor()
                        .getIme()
                        .toLowerCase()
                        .contains(tekst)
                ||
                knjiga.getAutor()
                        .getPrezime()
                        .toLowerCase()
                        .contains(tekst);

        String izabranaKategorija =
                filterKategorija.getValue();

        boolean kategorijaOdgovara =
                izabranaKategorija == null
                ||
                knjiga.getKategorija()
                        .equals(izabranaKategorija);

        return pretragaOdgovara &&
               kategorijaOdgovara;
    });
});

filterKategorija.setOnAction(e -> {

    String tekst =
            pretraga.getText().toLowerCase().trim();

    filtriraneKnjige.setPredicate(knjiga -> {

        boolean pretragaOdgovara =
                tekst.isEmpty()
                ||
                knjiga.getNaziv()
                        .toLowerCase()
                        .contains(tekst)
                ||
                knjiga.getAutor()
                        .getIme()
                        .toLowerCase()
                        .contains(tekst)
                ||
                knjiga.getAutor()
                        .getPrezime()
                        .toLowerCase()
                        .contains(tekst);

        String izabranaKategorija =
                filterKategorija.getValue();

        boolean kategorijaOdgovara =
                izabranaKategorija == null
                ||
                knjiga.getKategorija()
                        .equals(izabranaKategorija);

        return pretragaOdgovara &&
               kategorijaOdgovara;
               
    });
});



 // ==================== BRISANJE KNJIGE ====================
        
        desniDeo.getChildren().add(naslov);
        desniDeo.getChildren().add(naziv);
        desniDeo.getChildren().add(autor);
        desniDeo.getChildren().add(brojPrimeraka);
        
        leviDeo.getChildren().add(opis);
        leviDeo.getChildren().add(godinaStampe);
        leviDeo.getChildren().add(kategorija);
        
        unos.getChildren().add(desniDeo);
        unos.getChildren().add(leviDeo);
        
        dugmad.getChildren().add(dugmeDodaj);
        dugmad.getChildren().add(dugmeIzmeni);
        dugmad.getChildren().add(dugmeObrisi);

        alati.getChildren().add(pretraga);
        alati.getChildren().add(filterKategorija);
        alati.getChildren().add(sortiranje);
        
        sadrzaj.getChildren().add(unos);
        sadrzaj.getChildren().add(tabela);
        sadrzaj.getChildren().add(dugmad);
        sadrzaj.getChildren().add(alati);


        
        root.getChildren().add(sadrzaj);
        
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
