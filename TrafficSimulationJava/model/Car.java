package edu.erciyes.trafiksimulasyonu3.model;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.List;

//Bu sınıf simülasyondaki her bir aracı temsil eder. Konumunu, hareket yönünü, rengini ve hangi trafik ışığına bağlı olduğunu tutar.
//araç ne olduğunu bilir ne olması gerektiğini de controller bilir.

public class Car implements IDrawable {//interface i imlement etti
    public double x, y, dx, dy;//x ve y koordinatları .dx ve dy güncellenen koordinatlar
    private final Color color;
    private TrafficLight trafficLight;//aracın bağlı olduğu trafik ışığı

    public Car(double x, double y, double dx, double dy, Color color, TrafficLight trafficLight) {
        //constructor aracın başlangıç konumunu,hızını,rengini ve bağlı olduğu trafik ışığını ayarlar.
        this.x = x;//gelen ifadeleri sınıf değişkenlerine atıyorlar.
        this.y = y;
        this.dx = dx;
        this.dy = dy;
        this.color = color;
        this.trafficLight = trafficLight;
        //araç oluşturulurken constructor ın içindekiler atanıyor.
    }

    public void update(List<Car> allCars) {//aracın hareket edip etmeyeceği buradan belirlenir.

        //aynı şeritteki diğer araçları bul
        List<Car> sameLaneCars = allCars.stream()//stream() metodu bir collections(list) içinde daha iyi işlemler yapmamızı sağlıyor.
                .filter(other -> other != this && isInSameLane(other))//aynı yatay ya da dikey çizgide olup olmadığı kontrol edilir kendisi hariç.
                .sorted((a, b) -> compareByDirection(a, b))//öndeki araç önde olacak şekilde sırala
                .toList();

        boolean shouldStop = false;//eğer araç durmalıysa true olur

        //trafik ışığına yakında ve kırmızıysa
        if (isNearTrafficLight() && trafficLight.getState() != TrafficLight.State.GREEN) {
            shouldStop = true;//ışık yeşil değilse durmalı
        }

        //önünde başka araç varsa
        for (Car other : sameLaneCars) {
            if (isTooCloseTo(other)) {//aynı şeritte ve çok yakın başka bir araç varsa durur.
                shouldStop = true;
                break;
            }
        }

        if (!shouldStop) {//hareket ediyor konumu değişiyor.eğer durması grekmiyorsa
            x += dx;
            y += dy;

        }

    }

    //trafik ışığına yakın mı diye bakılır.
    private boolean isNearTrafficLight() {
        if (dx != 0) {
            return Math.abs(x - trafficLight.getX()) < 25;//25 birimden yakınsa yakın sayılmış oluyor.
        } else {
            return Math.abs(y - trafficLight.getY()) < 25;
        }
    }

    private boolean isInSameLane(Car other) {//iki araç aynı satırda veya aynı sütunda ise aynı şeritte oluyor.
        return (dx != 0 && this.y == other.y) || (dy != 0 && this.x == other.x);
    }

    //iki araç arasındaki mesafe yakın mı diye bakılır.
    private boolean isTooCloseTo(Car other) {
        double distance = dx != 0 ? other.x - this.x : other.y - this.y;
        if (dx < 0 || dy < 0) distance = -distance;
        return distance > 0 && distance < 40;//araçlar atsındaki mesafe 40 birimden azsa çok yakın demektir.
    }

    private int compareByDirection(Car a, Car b) {//Araçlar yatay gidiyorsa x'e göre, dikey gidiyorsa y'ye göre sıralanır.
        return dx != 0 ? Double.compare(a.x, b.x) : Double.compare(a.y, b.y);
    }

    @Override
    public void draw(GraphicsContext gc) { //interface deki draw() metodunu implement etti
        gc.setFill(color);

        double offsetX = 0;
        double offsetY = 0;//yazılar arası dikey boşluk
        //aracların yolu ortalaması
        if (dx > 0) { // Doğuya gidiyorsa
            offsetY = -3; // biraz aşağı kaydırıldı
            gc.fillRect(x, y + offsetY, 30, 15);
        } else if (dx < 0) { // Batıya gidiyorsa
            offsetY = -9; // zaten ortalı
            gc.fillRect(x, y + offsetY, 30, 15);
        } else if (dy > 0) { // Güneye gidiyorsa
            offsetX = -3; // biraz sağa kaydırıldı
            gc.fillRect(x + offsetX, y, 15, 30);
        } else if (dy < 0) { // Kuzeye gidiyorsa
            offsetX = -9; // zaten ortalı
            gc.fillRect(x + offsetX, y, 15, 30);
        }
    }
    public TrafficLight gettrafficLight ()
    {//bu constructor sayesinde trafficLight metodu çalışabilecek trafficlightcontroller ın içinde. çünkü private tanımlanmış y constructor ya get set metodu kullanılacak
        return trafficLight; //aracın bağlı olduğu trafik ışığını dönderir. bu sayede controller araca bakarak trafik ışığını anlamış oluyor.
    }
}
/*stream() metodu allCars listesindeki verileri Stream<Car> tipine dönüştürür.
Bu liste elemanları üzerinde tek tek işlem yapabilmemizi sağlar.
 */