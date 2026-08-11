import java.util.Iterator;
/**
 * Bu sınıf, OrderedGeneralTree sınıfını test etmek için bir sürücü programıdır.
 * Amaç: OrderedGeneralTree'nin tüm metotlarının işlevselliğini test etmek
 * ve çıktılarla doğrulama yapmaktır.
 */
public class Main {
    public static void main(String[] args) {
        // Yeni bir boş ağaç oluşturuluyor
        OrderedGeneralTree<String> tree = new OrderedGeneralTree<>();

        try {
            // Kök düğüm ekleme ve boşluk kontrolü
            System.out.println("Ağaç boş mu? " + tree.isEmpty());
            System.out.println("Kök A ekleniyor...");
            Position<String> root = tree.addRoot("A");
            System.out.println("Ağaç boş mu? " + tree.isEmpty());
            System.out.println("Ağacın kökü: " + tree.root().getElement());

            // Çocuk düğümler ekleniyor
            System.out.println("A düğümüne B, C, D çocukları ekleniyor...");
            Position<String> b = tree.addChild(root, "B");
            Position<String> c = tree.addChild(root, "C");
            Position<String> d = tree.addChild(root, "D");

            System.out.println("A'nın çocukları:");
            for (Position<String> child : tree.children(root)) {
                System.out.println("- " + child.getElement());
            }

            // numChildren metodu testi
            System.out.println("\nA düğümünün çocuk sayısı: " + tree.numChildren(root));


            // B düğümüne çocuk düğümler ekleniyor
            System.out.println("B düğümüne E ve F çocukları ekleniyor...");
            Position<String> e = tree.addChild(b, "E");
            Position<String> f = tree.addChild(b, "F");

            System.out.println("B'nin çocukları:");
            for (Position<String> child : tree.children(b)) {
                System.out.println("- " + child.getElement());
            }
            System.out.println("B düğümünün çocuk sayısı: " + tree.numChildren(b));
            System.out.println("C düğümünün çocuk sayısı: " + tree.numChildren(c));

            // D düğümüne bir çocuk ekleniyor
            System.out.println("D düğümüne G çocuğu ekleniyor...");
            Position<String> g = tree.addChild(d, "G");

            System.out.println("D'nin çocukları:");
            for (Position<String> child : tree.children(d)) {
                System.out.println("- " + child.getElement());
            }

            // Ağacın tamamı yazdırılıyor
            System.out.println("Ağaç görüntüleniyor:");
            tree.displayTree();

            // Ağacın detaylı bilgileri yazdırılıyor
            System.out.println("\nAğacın detaylı bilgileri:");
            tree.displayTreeWithDetails();

            // Size metodu- Ağacın toplam düğüm sayısı
            System.out.println("\nAğacın toplam düğüm sayısı: " + tree.size());

            // isInternal ve isExternal metodu testi
            System.out.println("\nA düğümü iç düğüm mü? " + tree.isInternal(root));
            System.out.println("B düğümü iç düğüm mü? " + tree.isInternal(b));
            System.out.println("E düğümü yaprak düğüm mü? " + tree.isExternal(e));
            System.out.println("C düğümü yaprak düğüm mü? " + tree.isExternal(c));

            // isRoot metodu testi
            System.out.println("\nA düğümü kök mü? " + tree.isRoot(root));
            System.out.println("B düğümü kök mü? " + tree.isRoot(b));

            // positions metodu testi
            System.out.println("\nAğacın tüm düğümleri (preorder):");
            for (Position<String> position : tree.positions()) {
                System.out.println("- " + position.getElement());
            }

            // iterator metodu testi
            System.out.println("\nAğacın elemanları (iterator ile):");
            Iterator<String> iterator = tree.iterator();
            while (iterator.hasNext()) {
                System.out.println("-> " + iterator.next());
            }

            // B düğümü kaldırılıyor
            System.out.println("\nB düğümü kaldırılıyor...");
            tree.remove(b);

            // Güncellenen ağaç yazdırılıyor
            System.out.println("\nB düğümü kaldırıldıktan sonra ağacın görüntüsü:");
            System.out.println();
            tree.displayTree();

            // Kalan düğümlerin detaylı bilgileri
            System.out.println("\nKalan düğümlerin detaylı bilgileri:");
            tree.displayTreeWithDetails();
            System.out.println();
            // Ağacın yeni düğüm sayısı
            System.out.println("B düğümü kaldırıldıktan sonra ağacın toplam düğüm sayısı: " + tree.size());
            System.out.println();
            System.out.println("B düğümü kaldırıldıktan sonra ağaçta gezinme");

            // positions metodu testi b yokken
            System.out.println("\nAğacın tüm düğümleri (preorder):");
            for (Position<String> position : tree.positions()) {
                System.out.println("- " + position.getElement());
            }

            // iterator metodu testi b yokken
            System.out.println("\nAğacın elemanları (iterator ile):");
            Iterator<String> iterator1 = tree.iterator();
            while (iterator1.hasNext()) {
                System.out.println("-> " + iterator1.next());
            }

            // **Hata testleri**
            try {
                // Geçersiz kök kaldırma testi
                System.out.println("\nKök düğüm kaldırma testi:");
                tree.remove(root); // Bu işlem hata vermelidir
            } catch (Exception ex) {
                System.out.println("Hata: Kök düğüm kaldırılamaz! (" + ex.getMessage() + ")");
            }

            try {
                // Null değer ekleme testi
                System.out.println("\nNull değer ekleme testi:");
                tree.addChild(null, null); // Bu işlem hata vermelidir
            } catch (Exception ex) {
                System.out.println("Hata: Ebeveyn ya da eleman null olamaz! (" + ex.getMessage() + ")");
            }

            try {
                // Geçersiz bir düğüm kaldırma testi
                System.out.println("\nGeçersiz düğüm kaldırma testi:");
                Position<String> invalidNode = null;
                tree.remove(invalidNode); // Bu işlem hata vermelidir
            } catch (Exception ex) {
                System.out.println("Hata: Düğüm bulunamadı ya da geçersiz! (" + ex.getMessage() + ")");
            }


        } catch (Exception ex) {
            System.out.println("Hata: " + ex.getMessage());
        }


    }
}
