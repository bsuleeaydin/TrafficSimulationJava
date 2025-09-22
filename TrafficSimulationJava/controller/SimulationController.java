package edu.erciyes.trafiksimulasyonu3.controller;


import edu.erciyes.trafiksimulasyonu3.view.SimulationView;
import edu.erciyes.trafiksimulasyonu3.model.TrafficLight;
import edu.erciyes.trafiksimulasyonu3.model.Car;
import edu.erciyes.trafiksimulasyonu3.model.CarFactory;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;

//Simulasyonun ana mantığını yönetir.
//Arabaların ve trafik ışıklarının güncellenmesini  kontrol eder.
//Bu sınıf simulasyonu başlatılmasını sağlar.

public class SimulationController {
    private SimulationView view;//simulasyon görünümü
    private List<Car> cars;
    private List<TrafficLight> lights;
    private TrafficLightController lightController;//trafik ışıklarını yönetecek controller(denetleyici).
    private Timeline timeline;//simulasyonun her bir adımını kontrol eden bir timeline
    private final int initialNorth, initialEast, initialWest, initialSouth;
    private boolean isPaused = false;

    public SimulationController(SimulationView view, int north, int east, int west, int south) {
        //görünümü ve her yönden gelen araç sayılarını alır.
        this.view = view;
        this.initialNorth = north;//paramaetrelerden gelen değerleri sınıf değişkenlerine atar.Bir nevi dönüşüm yapıyor yani.dIşarıdan gelen değerleri sınıf içine dönüştürüyor.
        this.initialEast = east;//böylelikle de değişken farkı olmuyor.
        this.initialWest = west;
        this.initialSouth = south;
        this.cars = new ArrayList<>();
        this.lights = new ArrayList<>();//ışık listesini başlatır.

        initializeTrafficLights();
        initializeCars();
        this.lightController = new TrafficLightController(lights, cars);

        setupButtonActions();
    }
    // Trafik ışıkları. 4 tane trafik ışığı oluşturur ve light listesine ekler.
    private void initializeTrafficLights() {
        TrafficLight lightNorth = new TrafficLight(210, 240, true, TrafficLight.Direction.NORTH);
        TrafficLight lightSouth = new TrafficLight(335, 340, true, TrafficLight.Direction.SOUTH);
        TrafficLight lightWest = new TrafficLight(235, 335, false, TrafficLight.Direction.WEST);
        TrafficLight lightEast = new TrafficLight(340, 210, false, TrafficLight.Direction.EAST);

        lights.add(lightNorth);
        lights.add(lightSouth);
        lights.add(lightWest);
        lights.add(lightEast);
    }
    //model nesneleri model de tanımlanır ama bunların örnekleri controler da oluşturulur.trafik ışıkları nesneleri oluşturup listeye ekledik.

    private void initializeCars() {//carFactory den araba ürettik.
        this.cars = CarFactory.createCars(initialNorth, initialSouth, initialEast, initialWest, lights);
    }

    public void startSimulation() {//simulasyon başlar.
        timeline = new Timeline(new KeyFrame(Duration.millis(50), e -> {
                update();
            }));
        timeline.setCycleCount(Timeline.INDEFINITE); // sonsuza dek çlaışıyor.
        timeline.play();
    }
    private void update( ) {
        if (isPaused) return;

        for (Car car : cars) {
            car.update(cars);
        }
        view.clearCanvas();
        view.drawRoads();
        view.drawCars(cars);
        view.drawTrafficLights(lights);
        view.drawTrees();
    }
    //duraklat ve resetle butonları
    private void setupButtonActions() {
        //duraklat
        view.getDuraklatButton().setOnAction(e -> togglePause());

        //resetle
        view.getResetleButton().setOnAction(e -> resetSimulation());
    }

    private void togglePause() {//duraklat butonu görevi
        isPaused = !isPaused;
        if (isPaused) {
            timeline.pause();
            view.getDuraklatButton().setText("Devam");
        } else {
            timeline.play();
            view.getDuraklatButton().setText("Duraklat");
        }
    }

    private void resetSimulation() {//resetle butonu görevi
        timeline.stop();
        view.clearCanvas();

        initializeCars();
        lightController = new TrafficLightController(lights, cars);//Arabaları ve trafik ışıklarını yeniden oluştur

        view.getDuraklatButton().setText("Duraklat");//Butonları sıfırlar
        view.getDuraklatButton().setDisable(false);
        isPaused = false;

        view.drawRoads();//çizimleri tekrar yapar.
        view.drawTrafficLights(lights);
        for (Car car : cars) {
            car.draw(view.getGraphicsContext());
        }

        startSimulation();
    }

//timeline daki her keyframe belirtilen zaman aralığında sırasıyla yürütülür.
}

