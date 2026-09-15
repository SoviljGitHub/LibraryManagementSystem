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
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import javafx.geometry.Pos;
import javafx.geometry.Insets;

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

        AutorService service = new AutorService();

        try {

            autor.getItems().addAll(
                service.pronadjiSveAutore()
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
        
        TableView<Knjiga> tabela = new TableView<>();
        
        ObservableList <Knjiga> listaKnjiga = FXCollections.observableArrayList();
        
        tabela.setItems(listaKnjiga);
        
        tabela.setFixedCellSize(85);

        tabela.setMaxWidth(800);
        tabela.setPrefHeight(280);
        
        // Učitavanje postojećih autora iz baze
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
        
        sadrzaj.getChildren().add(unos);
        sadrzaj.getChildren().add(dugmad);
        
        root.getChildren().add(sadrzaj);
        
        Scene scene = new Scene(root, 1200, 600);

        stage.setScene(scene);

        // Učitavanje CSS-a
        scene.getStylesheets().add(
                getClass()
                        .getResource("/ui/table.css")
                        .toExternalForm()
        );

        stage.show();
        
	}
	
    public static void main(String[] args) {

        launch(args);
    }

}
