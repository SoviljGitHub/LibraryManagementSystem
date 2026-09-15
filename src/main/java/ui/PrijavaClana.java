package ui;

import java.sql.SQLException;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

public class PrijavaClana extends Application {
	
	public void start(Stage stage) {
		
		stage.setTitle("Prijava clana");
		stage.setHeight(800);
		stage.setWidth(600);
		
		StackPane root = new StackPane();
		VBox sadrzaj = new VBox();
		
		sadrzaj.setAlignment(Pos.CENTER);
		sadrzaj.setSpacing(15);
		
		root.setStyle(
                "-fx-background-image: url('/images/background.png');" +
                "-fx-background-repeat: no-repeat;" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center;"
        );
		
		Button dugmeNazad = new Button ("Izadji");
		
		StackPane.setAlignment(dugmeNazad, Pos.TOP_RIGHT);
        StackPane.setMargin(dugmeNazad, new Insets(20));
        
        dugmeNazad.setPrefWidth(90);
        dugmeNazad.setPrefHeight(35);

        dugmeNazad.setStyle(
            "-fx-background-color: #6B4F3A;" +
            "-fx-text-fill: #FFF8ED;" +
            "-fx-background-radius: 10px;" +
            "-fx-font-size: 13px;" +
            "-fx-font-family: 'Georgia';" +
            "-fx-font-weight: bold;"
        );
        
        dugmeNazad.setOnMouseEntered(e -> {
            dugmeNazad.setStyle(
                "-fx-background-color: #8A6A4F;" +
                "-fx-text-fill: #FFF8ED;" +
                "-fx-background-radius: 10px;" +
                "-fx-font-size: 13px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
            );
        });
        
        dugmeNazad.setOnMouseExited(e -> {
            dugmeNazad.setStyle(
                "-fx-background-color: #6B4F3A;" +
                "-fx-text-fill: #FFF8ED;" +
                "-fx-background-radius: 10px;" +
                "-fx-font-size: 13px;" +
                "-fx-font-family: 'Georgia';" +
                "-fx-font-weight: bold;"
            );
        });
        
        Label naslov = new Label("Prijava člana");
		 
		   naslov.setStyle(
	                "-fx-font-size: 32px;" +
	                "-fx-font-weight: bold;" +
	                "-fx-font-family: 'Georgia';"
	        );
		   
		   TextField brojClanskeKarte = new TextField();
		   brojClanskeKarte.setPromptText("Broj članske karte");
		   
		   brojClanskeKarte.setMaxWidth(280);
	        brojClanskeKarte.setPrefHeight(40);

	        brojClanskeKarte.setStyle(
	            "-fx-background-color: #FFF8ED;" +
	            "-fx-border-color: #C8A77A;" +
	            "-fx-border-width: 1.5px;" +
	            "-fx-border-radius: 10px;" +
	            "-fx-background-radius: 10px;" +
	            "-fx-font-size: 15px;" +
	            "-fx-font-family: 'Georgia';"
	        );
	        
	        Button prijavaDugme = new Button("Prijavi se");
	        
	        prijavaDugme.setPrefWidth(250);
	        prijavaDugme.setPrefHeight(50);

	        prijavaDugme.setStyle(
	                "-fx-background-color: #C8A77A;" +
	                "-fx-text-fill: #3E2F24;" +
	                "-fx-background-radius: 12px;" +
	                "-fx-font-size: 15px;" +
	                "-fx-font-family: 'Georgia';" +
	                "-fx-font-weight: bold;"
	        );
	        
	        prijavaDugme.setOnMouseEntered(e -> {
	        	prijavaDugme.setStyle(
	                "-fx-background-color: #B08D57;" +
	                "-fx-text-fill: #3E2F24;" +
	                "-fx-background-radius: 12px;" +
	                "-fx-font-size: 15px;" +
	                "-fx-font-family: 'Georgia';" +
	                "-fx-font-weight: bold;"
	            );
	        });
	        
	        prijavaDugme.setOnMouseExited(e -> {
	        	prijavaDugme.setStyle(
	                "-fx-background-color: #C8A77A;" +
	                "-fx-text-fill: #3E2F24;" +
	                "-fx-background-radius: 12px;" +
	                "-fx-font-size: 15px;" +
	                "-fx-font-family: 'Georgia';" +
	                "-fx-font-weight: bold;"
	            );
	        });
	        
	        sadrzaj.getChildren().add(naslov);
	        sadrzaj.getChildren().add(brojClanskeKarte);
	        sadrzaj.getChildren().add(prijavaDugme);
	      
	        root.getChildren().add(sadrzaj);
	        root.getChildren().add(dugmeNazad);
	        
	        dugmeNazad.setOnAction(e-> { 
	        		AplikacijaBiblioteka pocetna = new AplikacijaBiblioteka();
	        		pocetna.start(stage);
	        });
	        
	        prijavaDugme.setOnAction(e-> {
	        
	        		
	        });
	        
			 Scene scene = new Scene(root, 600, 800);
			 stage.setScene(scene);
			 stage.show();
		   
		
	}
	
	public static void main(String[] args) {
	    launch(args);
	}



}
