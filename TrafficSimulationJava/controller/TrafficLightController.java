package edu.erciyes.trafiksimulasyonu3.controller;

import edu.erciyes.trafiksimulasyonu3.model.Car;
import edu.erciyes.trafiksimulasyonu3.model.TrafficLight;
import edu.erciyes.trafiksimulasyonu3.view.SimulationView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.util.HashMap;//hash tabanlı harita
import java.util.List;//liste arayüzü
import java.util.Map;//harita arayüzü


//Bu sınıf trafik ışıklarının zamanlama ve döngülerini yönetir. Işıkların belirli aralıklarla durum değiştirmesini sağlar.

public class TrafficLightController {
    private List<TrafficLight> lights;//Kontrol edilecek trafik ışıklarının listesi.
    private List<Car> cars;//simulasyondaki tüm araçların listesi
    private int currentGreenIndex = 0;//hangi ışık şu anda yeşil.
    private Timeline timeline;//ışıkların durumunu değiştirmek için kullanılan timeline
    private final int YELLOW_DURATION = 3;
    private final int TOTAL_CYCLE_TIME = 120;//başlangıçtaki döngü süresi


    public TrafficLightController(List<TrafficLight> lights, List<Car> allCars) {//constructor ışık ve araç listlerini alır ,döngüyü başlatır.
        this.lights = lights;//Işık listesini sınıf değişkenine atar.
        this.cars = allCars;

        startCycle();// Işık döngüsünü başlatan metodu çağırır.

    }
    private void startCycle() {//trafik ışıklarının döngüsünü başlatır.
        if (lights.isEmpty()) return;

        // İlk süreleri günceller. yoğunluğa göre sıralanacak
        lights.forEach(light -> System.out.println(light.getDirection() + ": " + light.getGreenDuration()));

        timeline = new Timeline();
        timeline.setCycleCount(Timeline.INDEFINITE);
        switchLightToGreen(currentGreenIndex);// İlk ışığı yeşil yapıyor en yoğununu

    }

    public void updateGreenDurations() {// Araç yoğunluğuna göre yeşil ışık sürelerini güncelliyor.
        Map<TrafficLight, Integer> trafficCounts = new HashMap<>(); // Her ışık için araç sayısını hesaplıyoruz. sayac haritası tanımladık.
        for (TrafficLight light : lights) {
            int count = (int) cars.stream()
                    .filter(car -> car.gettrafficLight() == light)
                    .count();
            trafficCounts.put(light, count);
        }
        // Işıkları araç yoğunluğuna göre azalan şekilde sıraladık. yani en yoğun olan yöne yeşil ışık ilk verilecek.
        lights.sort((a, b) -> {
            int countA = trafficCounts.getOrDefault(a, 0);
            int countB = trafficCounts.getOrDefault(b, 0);
            return Integer.compare(countB, countA); // Büyükten küçüğe sırala
        });

        // Toplam araç sayısı
        int totalCars = trafficCounts.values().stream().mapToInt(Integer::intValue).sum();
        if (totalCars == 0) {
            // Eğer hiç araç yoksa eşit dağıttık.
            // totalAvailableGreenTime: Toplam döngü süresinden tüm sarı ışık süreleri çıkarılarak elde edilen yeşil süre. kullanılabilir yeşil süre
            int equalDuration = (TOTAL_CYCLE_TIME - (lights.size() * YELLOW_DURATION)) / lights.size();
            lights.forEach(light -> {
                light.setGreenDuration(equalDuration);//her ışık eşit yeşil süre alır
                light.setRedDuration(TOTAL_CYCLE_TIME - equalDuration - YELLOW_DURATION);
            });
            return;
        }

        // Kullanılabilir toplam yeşil süre (toplam döngüden sarı süreleri çıkarılıyor)
        int totalAvailableGreenTime = TOTAL_CYCLE_TIME - (lights.size() * YELLOW_DURATION);

        // Araç varsa yoğunluğa göre süre atıyor.
        for (TrafficLight light : lights) {
            int carCount = trafficCounts.get(light);//başlangıçta bu ışıktaki araç yoğunluğu
            int duration = (int) (((double) carCount / totalCars) * totalAvailableGreenTime);//her ışığın yeşil süresi
            //araç yoğunluğu fazla olan yere daha fazla yeşil ışık yakıldı

            // Min 10, max (toplam süre - diğer minimumlar) süre veriliyor.
            duration = Math.max(10, Math.min(60, duration));

            light.setGreenDuration(duration);
            light.setRedDuration(TOTAL_CYCLE_TIME - duration - YELLOW_DURATION);//kırmızı süre
        }
    }

    private void switchLightToGreen(int index) {
        lights.forEach(light -> {light.setState(TrafficLight.State.RED);});//yeşilden önce tüm ışıklar kırmızı yapılıyor.
        updateGreenDurations();

        // Seçilen ışık yeşil yapılıyor.
        TrafficLight currentLight = lights.get(index);
        currentLight.setState(TrafficLight.State.GREEN);
        currentLight.setRemainingTime(currentLight.getGreenDuration());//şu anki yeşil ışığın kalan süresi

        // Geri sayım için Timeline oluşturdum.böylelikle animasyon çalışabielcek
        Timeline countdownTimeline = new Timeline(//yeşil ışığın simulasyon ekranında geri sayımı gösteriliyor.
                new KeyFrame(Duration.seconds(1), e -> {//Belirtilen sn sonrasında bu keyframe çalışacak.
                    int remainingTime = currentLight.getRemainingTime();
                    if (remainingTime > 0) {
                        currentLight.setRemainingTime(remainingTime - 1);
                    }
                })
        );//remainingBreenTime her sn azalır.
        countdownTimeline.setCycleCount(currentLight.getGreenDuration());
        countdownTimeline.play();

        // Yeşil süresi kadar bekleyip sarıya geçiyor
        timeline.getKeyFrames().setAll(//timeline daki tüm keyframe leri temizler ve yerine yeni bir tane koyar
                new KeyFrame(Duration.seconds(currentLight.getGreenDuration()), e -> {//bu keyframe belirtilen süre(currentLight.getGreenDuration()) sonra tetikleniyor ve lambda ifadesi çalıştırlıyor.yeşil ışığın yanma süresi
                    countdownTimeline.stop();
                    currentLight.setState(TrafficLight.State.YELLOW);//yeşil bitince sarıya geçiyor
                    currentLight.setRemainingTime(0);//yeşil bittikten sonra geri sayım sıfırlanıyor.

                    // Sarı süresi sonunda bir sonraki ışığa geçiyor
                    timeline.getKeyFrames().setAll(
                            new KeyFrame(Duration.seconds(YELLOW_DURATION), e2 -> {//sarı ışığın süresi kadar bekledikten sonra bu keyframe çalıştırılıyor.
                                currentLight.setState(TrafficLight.State.RED);//sarıdan sonra kırmızıya geçiyor.
                                currentGreenIndex = (currentGreenIndex + 1) % lights.size();//currentindex bir sonraki ışığa geçiyor.
                                updateGreenDurations(); // Yoğunlukları yeniden hesaplıyor.
                                switchLightToGreen(currentGreenIndex);//yeni ışık yeşile dönüyor.
                            })
                    );
                })
        );
        timeline.play();
    }

}

//keyframe belirtilen süre sonunda gerçekleşecek olayları tanımlıyor.
//duration keyframe in ne kadar sürede tetikleneceğini belirtir. her 50 milisaniyede bir keyframe devreye gireccek

/*Mevcut kodumuzda tüm yönlerdeki yeşil sürelerin toplamı 108 saniye olacaktır, 120 değil.
Bunun nedeni 120 saniyenin tüm ışıkların toplam döngüsü olması ve bu döngüye her ışığın sarı süresinin de dahil olmasıdır.
*/