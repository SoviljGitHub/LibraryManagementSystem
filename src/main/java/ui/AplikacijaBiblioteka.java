package ui;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class AplikacijaBiblioteka extends Application {

    @Override
    public void start(Stage stage) {

        stage.setTitle("Pocetni ekran");
        stage.setWidth(600);
        stage.setHeight(800);

        // Glavni kontejner - sadrzi pozadinu
        VBox root = new VBox();

        root.setStyle(
                "-fx-background-image: url('/images/background.png');" +
                "-fx-background-repeat: no-repeat;" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center;"
        );

        root.setPadding(new Insets(40));

        // Kontejner za sadrzaj koji zelimo da pomeramo
        VBox sadrzaj = new VBox();

        sadrzaj.setAlignment(Pos.CENTER);
        sadrzaj.setSpacing(20);

        // Pomeranje sadrzaja malo desno i gore
        sadrzaj.setTranslateX(20);
        sadrzaj.setTranslateY(-20);

        // Ikonica knjige
        Image book = new Image(
                getClass().getResourceAsStream("/images/book.png")
        );

        ImageView prikazSlike = new ImageView(book);

        prikazSlike.setFitWidth(120);
        prikazSlike.setFitHeight(120);
        prikazSlike.setPreserveRatio(true);

        // Naslov
        Label naslov = new Label("Dobrodošli u biblioteku Jovan Dučić - Sečanj ");

        naslov.setStyle(
                "-fx-font-size: 32px;" +
                "-fx-font-weight: bold;" +
                "-fx-font-family: 'Georgia';"
        );
        naslov.setPrefWidth(500);
        naslov.setWrapText(true);
        naslov.setAlignment(Pos.CENTER);
      

        // Razmak iznad i ispod naslova
        VBox.setMargin(naslov, new Insets(30, 0, 20, 0));

        // Podnaslov
        Label podnaslov = new Label("Izaberite način prijave");

        podnaslov.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-style: italic;"

        );

        // Dugme 1
        Button dugme1 = new Button("Prijavi se kao bibliotekar");

        dugme1.setPrefWidth(250);
        dugme1.setPrefHeight(50);

        dugme1.setStyle(
                "-fx-background-color: #C8A77A;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
        );
        
        dugme1.setOnMouseEntered(e -> {
            dugme1.setStyle(
                "-fx-background-color: #B08D57;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
            );
        });
        
        dugme1.setOnMouseExited(e -> {
            dugme1.setStyle(
                "-fx-background-color: #C8A77A;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
            );
        });
        
        // Dugme 2
        Button dugme2 = new Button("Registracija bibliotekara");

        dugme2.setPrefWidth(250);
        dugme2.setPrefHeight(50);

        dugme2.setStyle(
                "-fx-background-color: #C8A77A;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
        );
        
        dugme2.setOnMouseEntered(e -> {
            dugme2.setStyle(
                "-fx-background-color: #B08D57;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
            );
        });
        
        dugme2.setOnMouseExited(e -> {
            dugme2.setStyle(
                "-fx-background-color: #C8A77A;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
            );
        });

        // Dugme 3
        Button dugme3 = new Button("Prijavi se kao član");

        dugme3.setPrefWidth(250);
        dugme3.setPrefHeight(50);

        dugme3.setStyle(
                "-fx-background-color: #C8A77A;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
        );
        
        dugme3.setOnMouseEntered(e -> {
            dugme3.setStyle(
                "-fx-background-color: #B08D57;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
            );
        });
        
        dugme3.setOnMouseExited(e -> {
            dugme3.setStyle(
                "-fx-background-color: #C8A77A;" +
                "-fx-text-fill: #3E2F24;" +
                "-fx-background-radius: 12px;" +
                "-fx-font-size: 15px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
            );
        });

        // Dodavanje elemenata u sadrzaj
        sadrzaj.getChildren().add(prikazSlike);
        sadrzaj.getChildren().add(naslov);
        sadrzaj.getChildren().add(podnaslov);
        sadrzaj.getChildren().add(dugme1);
        sadrzaj.getChildren().add(dugme2);
        sadrzaj.getChildren().add(dugme3);

        // Dodavanje sadrzaja u glavni root
        root.getChildren().add(sadrzaj);
     
        Scene scene = new Scene(root, 600, 800);
        
        // Klik na dugme 1
        dugme1.setOnAction(e -> {
            PrijavaBibliotekara prijava = new PrijavaBibliotekara();
            prijava.start(stage);
        });

        // Klik na dugme 2
        dugme2.setOnAction(e -> {
        	RegistracijaBibliotekara registracija = new RegistracijaBibliotekara();
            registracija.start(stage);
        });

        // Klik na dugme 3
        dugme3.setOnAction(e -> {
        	PrijavaClana prijava1 = new PrijavaClana();
            prijava1.start(stage);
        });
        
        stage.setScene(scene);

        stage.show();

    }

    public static void main(String[] args) {

        launch(args);

    }
}