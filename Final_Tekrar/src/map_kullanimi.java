import java.util.HashMap;
import java.util.Map;

public class map_kullanimi {

    static void kelimeSayac()
    {
        String[] kelimeler = {"elma", "armut", "elma", "elma", "armut", "üzüm"};
        Map<String, Integer> sayac = new HashMap<>();
        for (String k : kelimeler) {
            sayac.put(k, sayac.getOrDefault(k, 0) + 1);//
        }
        System.out.println(sayac);
    }


    static void ornekMap()
    {
        Map<Integer, String> m = new HashMap<>();
        m.put(10, "Mehmet");
        m.put(20,"Rabia");
        m.put(30,"Alp");
        System.out.println("Boyut : " + m.size());
        for (Map.Entry<Integer, String> e : m.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }

    static void main()
    {
        ornekMap();
        kelimeSayac();
    }
}
