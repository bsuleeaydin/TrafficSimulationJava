package edu.erciyes.trafiksimulasyonu3.model;

import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;

//Farklı yönlerden gelen araçları kolayca oluşturmak için bir fabrika sınıfıdır.
public class CarFactory {

    public static List<Car> createCars(int north, int south, int west, int east, List<TrafficLight> lights) {
        List<Car> cars = new ArrayList<>();
        // Kuzey → Güney
        for (int i = 0; i < north; i++) {
            cars.add(new Car(275, -i * 60, 0, 2, Color.BLUE, lights.get(0)));
        }

        // Güney → Kuzey
        for (int i = 0; i < south; i++) {
            cars.add(new Car(325, 600 + i * 60, 0, -2, Color.RED, lights.get(1)));
        }

        // Batı → Doğu
        for (int i = 0; i < west; i++) {
            cars.add(new Car(-i * 60, 275, 2, 0, Color.GREEN, lights.get(2)));
        }

        // Doğu → Batı
        for (int i = 0; i < east; i++) {
            cars.add(new Car(600 + i * 60, 325, -2, 0, Color.ORANGE, lights.get(3)));
        }
        //statik bir metot. Belirtilen sayılarda ve yönlerde araçlar oluşturur ve bir List<Car> olarak döndürür.
        // Her araç ilgili trafik ışığına bağlanır.

        return cars;
    }
}

