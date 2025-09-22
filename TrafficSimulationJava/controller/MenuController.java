package edu.erciyes.trafiksimulasyonu3.controller;

import edu.erciyes.trafiksimulasyonu3.view.SimulationView;
import edu.erciyes.trafiksimulasyonu3.view.Menu;
import javafx.scene.control.Alert;
import javafx.stage.Stage;//stage sınıfını içe aktarır.

//Menudeki daki olayları(bbuton tıklama) yönetir ve simulasyonu başlatma mantığını içerir.

public class MenuController {
    private Menu view;

    public MenuController(Menu view) {
        this.view = view;
        attachEvents();//setonaction ı çağırır. event listener lar bulunuyor iinde. dinleyici butona basıldığında onun nasıl tepki verdiğini çalıştırıyor gibi bir şey sanırım.
    }

    private void attachEvents() {
        view.rastgeleBtn.setOnAction(e -> {
            view.sayi1.setText(String.valueOf((int) (Math.random() * 50)));
            view.sayi2.setText(String.valueOf((int) (Math.random() * 50)));
            view.sayi3.setText(String.valueOf((int) (Math.random() * 50)));
            view.sayi4.setText(String.valueOf((int) (Math.random() * 50)));
        });// dinleyiciler


        view.baslatBtn.setOnAction(e -> {
            try {
                int north = Integer.parseInt(view.sayi1.getText());//metin alanlarından girilen sayıları tamsayıya dönüştürür.
                int south = Integer.parseInt(view.sayi2.getText());
                int east = Integer.parseInt(view.sayi3.getText());
                int west = Integer.parseInt(view.sayi4.getText());

                // Değer aralığı kontrolü (0-50)
                validateRange(north, "Kuzey");
                validateRange(south, "Güney");
                validateRange(east, "Doğu");
                validateRange(west, "Batı");

                SimulationView simView = new SimulationView();//simulasyon ekranının görünümünü oluşturur.
                SimulationController simController = new SimulationController(simView, north, east, west, south);//simulasyon mantığını yönetecek controller oluşturur.
                simController.startSimulation();//simulasyonu başlatır.

                Stage simStage = new Stage();
                simStage.setTitle("Trafik Simülasyonu");
                simStage.setScene(new javafx.scene.Scene(simView, 600, 600));//Simülasyon görünümünü içeren yeni bir sahne oluşturur ve bu sahneyi yeni pencereye yerleştirir.
                simStage.show();
            }catch (NumberFormatException ex) {
                showAlert("Hatalı Giriş", "Lütfen sadece sayısal değerler giriniz!");
            } catch (IllegalArgumentException ex) {
                showAlert("Hatalı Aralık", ex.getMessage());
            }

        });
    }
    private void validateRange(int value, String direction) throws IllegalArgumentException {
        if (value < 0 || value > 50) {
            throw new IllegalArgumentException(direction + " yönü için 0-50 aralığında bir değer girmelisiniz!");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }//hata mesajı
}


