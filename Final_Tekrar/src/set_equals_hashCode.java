import java.util.HashSet;
import java.util.Set;

public class set_equals_hashCode {


    static void setKomutlar()
    {
        Set<Integer> b = Set.of(2, 3, 4);
        // 1. Kesişim: [2, 3]
        Set<Integer> a = new HashSet<>(Set.of(1, 2, 3));
        boolean kesisimDegisti = a.retainAll(b);
        System.out.println("Kesişim : " + a + " | değişti: " + kesisimDegisti + " | doğru: " + a.equals(Set.of(2, 3)));

        // 2. Birleşim: [1, 2, 3, 4]
        a = new HashSet<>(Set.of(1, 2, 3));
        boolean birlesimDegisti = a.addAll(b);
        System.out.println("Birleşim: " + a + " | değişti: " + birlesimDegisti + " | doğru: " + a.equals(Set.of(1, 2, 3, 4)));

        // 3. Fark: [1]
        a = new HashSet<>(Set.of(1, 2, 3));
        boolean farkDegisti = a.removeAll(b);
        System.out.println("Fark    : " + a + " | değişti: " + farkDegisti + " | doğru: " + a.equals(Set.of(1)));
    }



    static void setOrnek()
    {
        // set aynı şeyin listede iki kere bulunmaması gerektiği durumlarda kullanılır
        Set<String> s = new HashSet<>();
        s.add("Alp"); // eklenir true
        s.add("Mehmet");// eklenir true
        s.add("Alp");// eklenmez false
        System.out.println(s); // [Alp]

    }

    static void main()
    {
        //setOrnek();
        setKomutlar();
    }


}
