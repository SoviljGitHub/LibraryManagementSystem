package ui;

import java.sql.SQLException;

import javafx.application.Application;
import javafx.stage.Stage;
import service.BibliotekarService;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

public class PrijavaBibliotekara extends Application {
	
	 @Override
	    public void start(Stage stage) {
		 
	        stage.setTitle("Prijava bibliotekara");
	        stage.setWidth(600);
	        stage.setHeight(800);
		 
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
	        
	        Button dugmeNazad = new Button("Izadji");
	        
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
	        
	        Label naslov = new Label("Prijava bibliotekara ");
	        
	        naslov.setStyle(
	                "-fx-font-size: 32px;" +
	                "-fx-font-weight: bold;" +
	                "-fx-font-family: 'Georgia';"
	        );
	        
	        TextField username = new TextField();
	        username.setPromptText("Username");
	        
	        username.setMaxWidth(280);
	        username.setPrefHeight(40);

	        username.setStyle(
	            "-fx-background-color: #FFF8ED;" +
	            "-fx-border-color: #C8A77A;" +
	            "-fx-border-width: 1.5px;" +
	            "-fx-border-radius: 10px;" +
	            "-fx-background-radius: 10px;" +
	            "-fx-font-size: 15px;" +
	            "-fx-font-family: 'Georgia';"
	        );
	        
	        PasswordField lozinka = new PasswordField();
	        lozinka.setPromptText("Lozinka");
	        
	        lozinka.setMaxWidth(280);
	        lozinka.setPrefHeight(40);

	        lozinka.setStyle(
	            "-fx-background-color: #FFF8ED;" +
	            "-fx-border-color: #C8A77A;" +
	            "-fx-border-width: 1.5px;" +
	            "-fx-border-radius: 10px;" +
	            "-fx-background-radius: 10px;" +
	            "-fx-font-size: 15px;" +
	            "-fx-font-family: 'Georgia';"
	        );
	        
	        
	        Button dugmePrijava = new Button("Prijava");
	        dugmePrijava.setPrefWidth(250);
	        dugmePrijava.setPrefHeight(50);

	        dugmePrijava.setStyle(
	                "-fx-background-color: #C8A77A;" +
	                "-fx-text-fill: #3E2F24;" +
	                "-fx-background-radius: 12px;" +
	                "-fx-font-size: 15px;" +
	                "-fx-font-family: 'Georgia';" +
	                "-fx-font-weight: bold;"
	        );
	        
	        dugmePrijava.setOnMouseEntered(e -> {
	        	dugmePrijava.setStyle(
	                "-fx-background-color: #B08D57;" +
	                "-fx-text-fill: #3E2F24;" +
	                "-fx-background-radius: 12px;" +
	                "-fx-font-size: 15px;" +
	                "-fx-font-family: 'Georgia';" +
	                "-fx-font-weight: bold;"
	            );
	        });
	        
	        dugmePrijava.setOnMouseExited(e -> {
	        	dugmePrijava.setStyle(
	                "-fx-background-color: #C8A77A;" +
	                "-fx-text-fill: #3E2F24;" +
	                "-fx-background-radius: 12px;" +
	                "-fx-font-size: 15px;" +
	                "-fx-font-family: 'Georgia';" +
	                "-fx-font-weight: bold;"
	            );
	        });
	        
	        
	        sadrzaj.getChildren().add(naslov);
	        sadrzaj.getChildren().add(username);
	        sadrzaj.getChildren().add(lozinka);
	        sadrzaj.getChildren().add(dugmePrijava);

	        root.getChildren().add(sadrzaj);
	        root.getChildren().add(dugmeNazad);
	        
	        dugmeNazad.setOnAction(e -> {
	            AplikacijaBiblioteka pocetna = new AplikacijaBiblioteka();
	            pocetna.start(stage);
	        });
	        
	        dugmePrijava.setOnAction(e -> {
	            
	        	String usernameUnos = username.getText();
	        	String lozinkaUnos = lozinka.getText();
	        	
	        	BibliotekarService service = new BibliotekarService();
	        	
	        	try {
	        		service.loginBibliotekara(usernameUnos, lozinkaUnos);
	        	    
	        		 GlavniEkranBibliotekara ekran = new GlavniEkranBibliotekara();
	        		    ekran.start(stage);
	        		
			}  catch (IllegalArgumentException e1) {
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
	        
	        Scene scene = new Scene(root, 600, 800);
	        stage.setScene(scene);

	        stage.show();
		 
	 }
	 
	 public static void main(String[] args) {
		    launch(args);
		}

}
