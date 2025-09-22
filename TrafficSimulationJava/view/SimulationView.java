package edu.erciyes.trafiksimulasyonu3.view;


import edu.erciyes.trafiksimulasyonu3.model.TrafficLight;
import edu.erciyes.trafiksimulasyonu3.model.Car;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;


import java.util.List;
import java.util.Map;


//Simülasyonun görsel temsilini (yollar, arabalar, trafik ışıkları) çizeceği alanı sağlar

public class SimulationView extends BorderPane {
    private final Canvas canvas;//canvas nesnesine çizim yapılır.

    public Button duraklatBtn = new Button("duraklat");
    public Button resetleBtn = new Button("resetle");


    public SimulationView() {
        canvas = new Canvas(600, 700);
        this.setCenter(canvas);//canvası center a koyduk
        StackPane stackPane = new StackPane();//stackpane içinde canvas ve butonları yeleştireceğimiz bir pane
        stackPane.getChildren().add(canvas);// stackpane'e canvası ekledik

        Pane btnPane = new Pane();//butonları konumlandırmak için bir pane kullandık
        duraklatBtn.setLayoutX(10);//sol alt konum
        duraklatBtn.setLayoutY(540);

        resetleBtn.setLayoutX(10);//diğerinin altı
        resetleBtn.setLayoutY(570);

       btnPane.getChildren().addAll(duraklatBtn, resetleBtn);
       stackPane.getChildren().add(btnPane);
       this.setCenter(stackPane);//merkezde tutuluyor

    }

    //yol çizimi
    public void drawRoads() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.LIGHTGREEN);
        gc.fillRect(0, 0, 600, 600);

        gc.setFill(Color.DARKGREY);
        gc.fillRect(260, 0, 80, 600);   //  dik yol
        gc.fillRect(0, 260, 600, 80);   //  yatay yol

        gc.setFill(Color.GRAY.brighter());
        gc.fillRect(260, 260, 80, 80);   //  orta kısım

        gc.setStroke(Color.WHITE);//ortadaki çizgiler
        gc.setLineWidth(4);
        gc.setLineDashes(20, 20);

        for (int y = 0; y < 600; y += 40) {
            gc.strokeLine(300, y, 300, y + 20);
        }
        for (int x = 0; x < 600; x += 40) {
            gc.strokeLine(x, 300, x + 20, 300);
        }
    }
    //arabaların canvasa çizimi
    public void drawCars(List<Car> cars) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        for (Car car : cars) {
            car.draw(gc); // IDrawable dan alıyoruz
        }
    }
    //trafik ışıklarının canvasa çizimi
    public void drawTrafficLights(List<TrafficLight> lights) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        for (TrafficLight light : lights) {
            light.draw(gc); // IDrawable dan alıyoruz.
        }
    }
    private Image treeImage=new Image("file:src/main/resources/tree.png");
    public void drawTree(GraphicsContext gc, double centerX, double centerY) {//tek bir ağaç çiziyor.bir ağacın özellikleri
        double width = 70;  // Resmin genişliği
        double height = 70; // Resmin yüksekliği
        gc.drawImage(treeImage, centerX - width / 2, centerY - height / 2, width, height);

    }
    public void drawTrees() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        drawTree(gc, 200, 100);
        drawTree(gc, 500, 100);
        drawTree(gc, 100, 500);
        drawTree(gc, 500, 500);
    }

    public void clearCanvas() {
        getGraphicsContext().clearRect(0, 0, 600, 600);
    }

    public GraphicsContext getGraphicsContext() {
        return canvas.getGraphicsContext2D();
    }

    public Button getDuraklatButton() {
        return duraklatBtn;
    }

    public Button getResetleButton() {
        return resetleBtn;
    }

}
//borderpane de otomatik hizalama vs. varken pane de yok. Pane de manuel olarak hizalanıyor.Bu yüzden borderpane'i kullandık.
//bu yüzden borderpane daha gelişmiş bir layout tur.
//stackpane bileşenleri üst üste koyar
