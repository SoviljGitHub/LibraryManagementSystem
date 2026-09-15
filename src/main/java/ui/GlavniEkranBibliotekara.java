package ui;

import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class GlavniEkranBibliotekara extends Application {

	public void start(Stage stage) {
        stage.setTitle("Glavna strana biblotekara");
        stage.setWidth(1200);
        stage.setHeight(600);
        
        HBox root = new HBox();
        
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);
        
        root.setStyle(
                "-fx-background-image: url('/images/pocetnaBibliotekar.png');" +
                "-fx-background-repeat: no-repeat;" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center;"
        );
        
        
        Button dugmePozajmice = new Button();

        Image pozajmiceSlika = new Image(
            getClass().getResourceAsStream("/images/dugmePozajmice.png")
        );

        ImageView pozajmicePrikaz = new ImageView(pozajmiceSlika);

        pozajmicePrikaz.setFitWidth(180);
        pozajmicePrikaz.setFitHeight(180);
        pozajmicePrikaz.setPreserveRatio(true);

        dugmePozajmice.setGraphic(pozajmicePrikaz);

        dugmePozajmice.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-border-color: transparent;"
        );
        
        dugmePozajmice.setOnMouseEntered(e -> {
            dugmePozajmice.setScaleX(1.1);
            dugmePozajmice.setScaleY(1.1);
        });

        dugmePozajmice.setOnMouseExited(e -> {
            dugmePozajmice.setScaleX(1.0);
            dugmePozajmice.setScaleY(1.0);
        });
        
        Button dugmeKazna = new Button();
        
        Image kaznaSlika = new Image(
                getClass().getResourceAsStream("/images/dugmeKazna.png")
            );

            ImageView kaznaPrikaz = new ImageView(kaznaSlika);

            kaznaPrikaz.setFitWidth(180);
            kaznaPrikaz.setFitHeight(180);
            kaznaPrikaz.setPreserveRatio(true);

            dugmeKazna.setGraphic(kaznaPrikaz);

            dugmeKazna.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: transparent;"
            );
            
            dugmeKazna.setOnMouseEntered(e -> {
                dugmeKazna.setScaleX(1.1);
                dugmeKazna.setScaleY(1.1);
            });

            dugmeKazna.setOnMouseExited(e -> {
                dugmeKazna.setScaleX(1.0);
                dugmeKazna.setScaleY(1.0);
            });
        
            Button dugmeAutor = new Button();

            Image autorSlika = new Image(
                getClass().getResourceAsStream("/images/dugmeAutor.png")
            );

            ImageView autorPrikaz = new ImageView(autorSlika);

            autorPrikaz.setFitWidth(180);
            autorPrikaz.setFitHeight(180);
            autorPrikaz.setPreserveRatio(true);

            dugmeAutor.setGraphic(autorPrikaz);

            dugmeAutor.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: transparent;"
            );
            
            dugmeAutor.setOnMouseEntered(e -> {
                dugmeAutor.setScaleX(1.1);
                dugmeAutor.setScaleY(1.1);
            });

            dugmeAutor.setOnMouseExited(e -> {
                dugmeAutor.setScaleX(1.0);
                dugmeAutor.setScaleY(1.0);
            });
            
            Button dugmeKnjiga = new Button();

            Image knjigaSlika = new Image(
                getClass().getResourceAsStream("/images/dugmeKnjiga.png")
            );

            ImageView knjigaPrikaz = new ImageView(knjigaSlika);

            knjigaPrikaz.setFitWidth(180);
            knjigaPrikaz.setFitHeight(180);
            knjigaPrikaz.setPreserveRatio(true);

            dugmeKnjiga.setGraphic(knjigaPrikaz);

            dugmeKnjiga.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: transparent;"
            );
            
            dugmeKnjiga.setOnMouseEntered(e -> {
                dugmeKnjiga.setScaleX(1.1);
                dugmeKnjiga.setScaleY(1.1);
            });

            dugmeKnjiga.setOnMouseExited(e -> {
                dugmeKnjiga.setScaleX(1.0);
                dugmeKnjiga.setScaleY(1.0);
            });
            
            
            Button dugmeClan = new Button();

            Image clanSlika = new Image(
                getClass().getResourceAsStream("/images/dugmeClan.png")
            );

            ImageView clanPrikaz = new ImageView(clanSlika);

            clanPrikaz.setFitWidth(180);
            clanPrikaz.setFitHeight(180);
            clanPrikaz.setPreserveRatio(true);

            dugmeClan.setGraphic(clanPrikaz);

            dugmeClan.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: transparent;"
            );
            
            dugmeClan.setOnMouseEntered(e -> {
            	dugmeClan.setScaleX(1.1);
            	dugmeClan.setScaleY(1.1);
            });

            dugmeClan.setOnMouseExited(e -> {
            	dugmeClan.setScaleX(1.0);
            	dugmeClan.setScaleY(1.0);
            });
        
        root.getChildren().add(dugmePozajmice);
        root.getChildren().add(dugmeKazna);
        root.getChildren().add(dugmeAutor);
        root.getChildren().add(dugmeKnjiga);
        root.getChildren().add(dugmeClan);
        
        dugmeAutor.setOnAction(e -> {
        	AutorStranica autor = new AutorStranica();
        	autor.start(stage);
        	
        });
        
        Scene scene = new Scene(root, 600, 800);
        stage.setScene(scene);

        stage.show();
        
		
	}
	
	 public static void main(String[] args) {
		    launch(args);
		}

}
