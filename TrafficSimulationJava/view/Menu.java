package edu.erciyes.trafiksimulasyonu3.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

//Kullanıcıdan veri aldığımız sınıf. Kaç araç giriliyor diye veri alıyor.

public class Menu extends VBox {//vbox tan türetiliyor ve dikey bir düzenleyici.
    public TextField sayi1 = new TextField();
    public TextField sayi2 = new TextField();
    public TextField sayi3 = new TextField();
    public TextField sayi4 = new TextField();
    public Button rastgeleBtn = new Button("Rastgele Üret");
    public Button baslatBtn = new Button("Simülasyonu Başlat");

    public Menu() {
        Label bilgiLabel = new Label("Lütfen her yön için araç sayısı giriniz ya da random üretiniz!");

        GridPane grid = new GridPane();//gridpane oluşturur.
        grid.setPadding(new Insets(10));
        grid.setVgap(10);
        grid.setHgap(10);
        grid.setAlignment(Pos.CENTER);//boşluklar ve hizalama

        grid.add(bilgiLabel, 0, 0, 2, 1);
        grid.add(new Label("KUZEY : "), 0, 1);
        grid.add(sayi1, 1, 1);
        grid.add(new Label("GÜNEY : "), 0, 2);
        grid.add(sayi2, 1, 2);
        grid.add(new Label("BATI  : "), 0, 3);
        grid.add(sayi3, 1, 3);
        grid.add(new Label("DOĞU  : "), 0, 4);
        grid.add(sayi4, 1, 4);
        grid.add(rastgeleBtn, 1, 5);//belirli satır ve sütunlara ekler.

        HBox kontrol = new HBox(10, baslatBtn);//yatay
        kontrol.setAlignment(Pos.CENTER);
        kontrol.setPadding(new Insets(10));

        this.getChildren().addAll(grid, kontrol);//getchildren grid ve kontrol u ana vbox a yükler.
        this.setPadding(new Insets(20));//vbox ın iç boşluğu

    }
}


