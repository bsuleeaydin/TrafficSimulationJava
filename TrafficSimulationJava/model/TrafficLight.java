package edu.erciyes.trafiksimulasyonu3.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

// Bu sınıf simülasyondaki trafik ışıklarını temsil eder. Durumunu (KIRMIZI, YEŞİL, SARI) ve çizimini yönetir.
public class TrafficLight implements IDrawable {
    public enum State { RED, GREEN,YELLOW }
    public enum Direction { NORTH, SOUTH, EAST, WEST }//yön ekleyerek hangi trafik ışığı hangi yöne bağlı onu belirttik

    private int RedDuration;
    private int GreenDuration; // başlangıç değeri

    private double x, y;//trafik ışığının x ve y koordinatları
    private State state = State.RED;//trafik ışığının başlangıç durumu:kırmızı
    private boolean isHorizontal;//yatay mı dikey mi belirtir.
    private Direction direction;

    public TrafficLight(double x, double y,boolean isHorizontal,Direction direction) {
        //constructor konumu ve yatay, dikey bilgisini ayarlar. Başlangıç değerlerini atar.
        this.x = x;
        this.y = y;
        this.isHorizontal = isHorizontal;
        this.direction = direction;
    }
    @Override
    public void draw(GraphicsContext gc) {//Trafik ışığını GraphicsContext üzerine çizen metot.
        //zaten draw() metodu ışıkları  güncellediğinden ekstra bir update metoduna gerek yok
        gc.setFill(Color.BLACK);// trafik ışığı kutusunu çizer.

        if (isHorizontal) {//sadece aktif olanın rengini doldurur diğerlerini siyah bırakır.
            // Yatay trafik ışığı
            gc.fillRect(x, y, 45, 15);

            gc.setFill(state == State.RED ? Color.RED : Color.BLACK);
            gc.fillOval(x + 1.5, y + 1.5, 12, 12);

            gc.setFill(state == State.YELLOW ? Color.YELLOW : Color.BLACK);
            gc.fillOval(x + 16, y + 1.5, 12, 12);

            gc.setFill(state == State.GREEN ? Color.LIMEGREEN : Color.BLACK);
            gc.fillOval(x + 30.5, y + 1.5, 12, 12);
        } else {
            // Dikey trafik ışığı
            gc.fillRect(x, y, 15, 45);

            gc.setFill(state == State.RED ? Color.RED : Color.BLACK);
            gc.fillOval(x + 1.5, y + 1.5, 12, 12);

            gc.setFill(state == State.YELLOW ? Color.YELLOW : Color.BLACK);
            gc.fillOval(x + 1.5, y + 16, 12, 12);

            gc.setFill(state == State.GREEN ? Color.LIMEGREEN : Color.BLACK);
            gc.fillOval(x + 1.5, y + 30.5, 12, 12);
        }

        //yön label ini gösteriyor.trafik ışığı üzerindeki yön ifadeleri
        gc.setFill(Color.BLACK);
        String label = state.toString() + ": " + remainingTime.get() + "s";

        switch (direction) {
            case NORTH:
                gc.fillText(label, x -13, y -7);  // yukarıda
                gc.fillText("N", x -12, y +10);      // ışığın içinde
                break;
            case SOUTH:
                gc.fillText(label, x + 10, y + 30);  // aşağıda
                gc.fillText("S", x +48, y + 13);    // solunda
                break;
            case EAST:
                gc.fillText(label, x +17, y +40);  // üstünde
                gc.fillText("E", x + 7, y - 5);     // üst köşede
                break;
            case WEST:
                gc.fillText(label, x - 63, y + 15);  // soluna doğru
                gc.fillText("W", x + 0, y + 55);     // altında
                break;
        }
    }
    private IntegerProperty remainingTime = new SimpleIntegerProperty(0);

    public IntegerProperty remainingTimeProperty() {
        return remainingTime;
    }

    public State getState() {//ışığın mevcut durumunu dönderir.
        return state;
    }

    public void setState(State state) {//ışığın durumunu ayarlayan metot.
        this.state = state;
    }
    public Direction getDirection() {
        return direction;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setGreenDuration(int duration) {
        this.GreenDuration = duration;
    }

    public int getGreenDuration() {
        return GreenDuration;
    }
    public int getRedDuration(){
        return RedDuration;
    }
    public void setRedDuration(int duration) {
        this.RedDuration = duration;
    }

    // Geri sayım süresini güncelleyen metot
    public void setRemainingTime(int value) {
        remainingTime.set(value);
    }

    public int getRemainingTime() {
        return remainingTime.get();
    }

//Getter sayesinde private değişkenlere dışarıdan erişebiliriz. setter sayesinde ise değişkebleri dışarıdan değiştirebiliriz.

}
