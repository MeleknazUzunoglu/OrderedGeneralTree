import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/**
 * OrderedGeneralTree sınıfı, genel bir ağacın ikili ağaç temsiline dayalı bir uygulamasıdır.
 * Bu sınıf, bir ağacın düğümlerini (pozisyonlarını) yönetmek için gerekli yöntemleri sağlar.
 * Düğümler sıralı bir şekilde eklenir ve her düğümün çocukları, kardeşleri ve ebeveyni takip edilir.
 *
 * @param <E> Ağacın düğümlerinde saklanan elemanların türü
 */
public class OrderedGeneralTree<E> implements Tree<E> {

    private Node<E> root; // Ağacın kök düğümünü temsil eder
    private int size;     // Ağacın toplam düğüm sayısını tutar

    /**
     * OrderedGeneralTree sınıfı için varsayılan kurucu.
     * Başlangıçta ağaç boştur ve kök düğüm null olarak ayarlanır.
     */
    public OrderedGeneralTree() {
        root = null; // Ağacın başlangıçta kökü yoktur
        size = 0;  // Ağaç başlangıçta boştur
    }
    /**
     * Ağacın kök düğümünü döndürür.
     * Eğer ağaç boşsa bir hata fırlatır.
     *
     * @return Ağacın kök düğümü
     * @throws IllegalStateException Eğer ağaç boşsa
     */
    @Override
    public Position<E> root() {
        if (isEmpty()) throw new IllegalStateException("Tree is empty! No root exists.");
        return root;
    }

    /**
     * Verilen düğümün ebeveynini döndürür.
     * Eğer düğüm kökse bir hata fırlatır.
     *
     * @param p Geçerli bir düğümün pozisyonu
     * @return Verilen düğümün ebeveyni
     * @throws IllegalStateException Eğer düğüm kökse
     */
    @Override
    public Position<E> parent(Position<E> p) {
        Node<E> node = validate(p);
        if (node.getParent() == null) throw new IllegalStateException("Node has no parent (it is the root).");
        return node.getParent();
    }
    /**
     * Verilen düğümün çocuklarını içeren bir iterable koleksiyon döndürür.
     *
     * @param p Geçerli bir düğümün pozisyonu
     * @return Verilen düğümün çocuklarının pozisyonlarını içeren bir koleksiyon
     * @throws IllegalArgumentException Eğer düğüm geçerli değilse
     */
    @Override
    public Iterable<Position<E>> children(Position<E> p) {
        Node<E> node = validate(p);
        List<Position<E>> children = new ArrayList<>();
        Node<E> child = node.getFirstChild();
        while (child != null) {
            children.add(child);
            child = child.getNextSibling();
        }
        return children;
    }
    /**
     * Ağacın toplam düğüm sayısını döndürür.
     *
     * @return Ağacın toplam düğüm sayısı
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Ağacın boş olup olmadığını kontrol eder.
     *
     * @return true, eğer ağaç boşsa; false, aksi takdirde
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Ağaca bir kök düğüm ekler.
     *
     * Bu metot, ağacın boş olması durumunda çalışır ve belirtilen elemanla bir kök düğüm oluşturur.
     * Eğer ağaç zaten bir köke sahipse, hata fırlatır.
     *
     * @param e Kök düğümün saklayacağı eleman
     * @return Yeni oluşturulan kök düğümün pozisyonu
     * @throws IllegalStateException Eğer ağaç zaten bir köke sahipse
     */
    public Position<E> addRoot(E e) {
        // Ağacın zaten bir kökü varsa hata fırlat
        if (!isEmpty()) throw new IllegalStateException("Ağaç zaten bir köke sahip!");
        // Yeni kök düğüm oluştur ve gerekli referansları ayarla
        root = new Node<>(e, null, null, null);// Ebeveyn, çocuk ve kardeş referansları null
        size = 1;// Ağacın boyutunu 1 olarak ayarla (sadece kök var)
        return root;// Kök düğümün pozisyonunu döndür
    }

    /**
     * Belirtilen düğüme bir çocuk düğüm ekler.
     *
     * Çocuk düğüm, belirtilen düğümün mevcut çocukları varsa onların sonuna eklenir.
     * Eğer düğümün daha önce bir çocuğu yoksa, yeni düğüm ilk çocuk olarak eklenir.
     *
     * @param p Çocuğun ekleneceği düğümün pozisyonu
     * @param e Yeni eklenen çocuğun saklayacağı eleman
     * @return Eklenen çocuğun pozisyonu
     * @throws IllegalArgumentException Eğer p geçerli bir düğüm pozisyonu değilse
     */
    public Position<E> addChild(Position<E> p, E e) {
        Node<E> parent = validate(p);// Pozisyonun geçerli bir düğüm olduğunu doğrula
        // Yeni düğüm oluştur (ebeveyn düğüm, null çocuklar ve null kardeşler ile)
        Node<E> newNode = new Node<>(e, parent, null, null);

        // Ebeveynin zaten bir çocuğu yoksa, yeni düğüm ilk çocuk olur
        if (parent.getFirstChild() == null) {
            parent.setFirstChild(newNode);// Yeni düğümü ilk çocuk olarak ayarla
        } else {
            Node<E> sibling = parent.getFirstChild();// Ebeveynin zaten bir veya daha fazla çocuğu varsa
            while (sibling.getNextSibling() != null) {// Çocuk zincirinin sonuna kadar ilerle
                sibling = sibling.getNextSibling();
            }
            sibling.setNextSibling(newNode);// Yeni düğümü son kardeş olarak ekle
        }
        size++;// Ağacın toplam düğüm sayısını artır
        return newNode;// Yeni eklenen düğümün pozisyonunu döndür
    }
    /**
     * Belirtilen düğümü ağacın yapısından kaldırır.
     *
     * Bu işlem sırasında:
     * 1. Eğer düğümün çocukları varsa, bu çocuklar düğümün ebeveynine bağlanır.
     * 2. Düğüm, ebeveyninin çocuk listesinde veya kardeş zincirinde güncellenir.
     *
     * Kök düğümün kaldırılması desteklenmez ve bu durumda hata fırlatılır.
     *
     * @param p Kaldırılacak düğümün pozisyonu
     * @return Kaldırılan düğümde saklanan eleman
     * @throws IllegalStateException Eğer kök düğüm kaldırılmaya çalışılırsa
     * @throws IllegalArgumentException Eğer p geçerli bir pozisyon değilse
     */
    public E remove(Position<E> p) {
        Node<E> node = validate(p);// Düğümün geçerliliğini kontrol et ve düğüm nesnesine çevir
        if (node == root) throw new IllegalStateException("The root node cannot be removed!");// Kök düğüm kaldırılmaya çalışılıyorsa hata fırlat

        // Düğümün ebeveynini ve ilk çocuğunu al
        Node<E> parent = node.getParent();
        Node<E> child = node.getFirstChild();

        if (parent.getFirstChild() == node) {  // Ebeveynin ilk çocuğunu güncelle
            parent.setFirstChild(node.getNextSibling());// Eğer düğüm ebeveynin ilk çocuğu ise, ebeveynin çocuk referansını düğümün sonraki kardeşine yönlendir
        } else {
            // Aksi takdirde, kardeş zincirinde düğümü bul ve bağlantıları güncelle
            Node<E> sibling = parent.getFirstChild();
            while (sibling.getNextSibling() != node) {
                sibling = sibling.getNextSibling();
            }
            sibling.setNextSibling(node.getNextSibling());// Düğümün kardeş referansını atla
        }

        if (child != null) {// Düğümün çocukları varsa, bu çocukları ebeveyne bağla
            Node<E> lastChild = child; // Çocuk zincirinin son düğümünü bul
            while (lastChild.getNextSibling() != null) {
                lastChild = lastChild.getNextSibling();
            }
            lastChild.setNextSibling(parent.getFirstChild());// Çocuk zincirini ebeveynin mevcut çocuk zincirinin başına ekle
            parent.setFirstChild(child);

            Node<E> temp = child;// Tüm çocukların ebeveyn referansını güncelle
            while (temp != null) {
                temp.setParent(parent);// Yeni ebeveyn düğümünü ayarla
                temp = temp.getNextSibling();// Bir sonraki çocuğa geç
            }
        }
        size--; // Ağaç boyutunu bir azalt
        
        E temp = node.getElement(); // Elemanı sakla
        
        // Düğümü geçersiz yap (Böylece tekrar silinmeye çalışılırsa hata fırlatır)
        node.setElement(null);
        node.setParent(null);     
        node.setFirstChild(null);
        node.setNextSibling(null);
        
        return temp; // Saklanan elemanı döndür
    }

    /**
     * Verilen düğümün çocuk sayısını döndürür.
     *
     * @param p Çocuk sayısı kontrol edilecek düğüm
     * @return Çocuk sayısı
     * @throws IllegalArgumentException Eğer p geçerli bir düğüm değilse
     */
    @Override
    public int numChildren(Position<E> p) throws IllegalArgumentException {
        Node<E> node = validate(p);
        int count = 0;
        Node<E> child = node.getFirstChild();
        while (child != null) {
            count++;
            child = child.getNextSibling();
        }
        return count;
    }
    /**
     * Verilen düğümün iç düğüm olup olmadığını kontrol eder.
     * İç düğümler en az bir çocuğa sahiptir.
     *
     * @param p Kontrol edilecek düğüm
     * @return true, eğer düğüm iç düğümse; false, aksi takdirde
     * @throws IllegalArgumentException Eğer p geçerli bir düğüm değilse
     */
    @Override
    public boolean isInternal(Position<E> p) throws IllegalArgumentException {
        return numChildren(p) > 0; // Eğer çocuğu varsa internal düğümdür
    }

    /**
     * Verilen düğümün yaprak düğüm olup olmadığını kontrol eder.
     * Yaprak düğümler hiçbir çocuğa sahip değildir.
     *
     * @param p Kontrol edilecek düğüm
     * @return true, eğer düğüm yaprak düğümse; false, aksi takdirde
     * @throws IllegalArgumentException Eğer p geçerli bir düğüm değilse
     */
    @Override
    public boolean isExternal(Position<E> p) throws IllegalArgumentException {
        return numChildren(p) == 0; // Eğer çocuğu yoksa external düğümdür
    }

    /**
     * Verilen düğümün kök olup olmadığını kontrol eder.
     *
     * @param p Kontrol edilecek düğüm
     * @return true, eğer düğüm kökse; false, aksi takdirde
     * @throws IllegalArgumentException Eğer p geçerli bir düğüm değilse
     */
    @Override
    public boolean isRoot(Position<E> p) throws IllegalArgumentException {
        return p == root; // Eğer düğüm kök düğümse true döner
    }
    /**
     * Ağacın tüm pozisyonlarını içeren bir iterable koleksiyon döndürür.
     * Pozisyonlar preorder sırasına göre döndürülür.
     * Preorder traversal, ağacı köklü sırayla (root-first) dolaşarak düğümleri bir listeye toplar
     * @return Ağacın pozisyonlarını içeren bir iterable koleksiyon
     */
    @Override
    public Iterable<Position<E>> positions() {
        List<Position<E>> snapshot = new ArrayList<>();
        if (!isEmpty()) {
            preorderTraversal(root, snapshot); // Preorder traversal ile pozisyonları toplar
        }
        return snapshot;
    }
    /**
     * Ağacı preorder (öncelikli sıra) yöntemine göre dolaşır ve düğümleri bir listeye ekler.
     *
     * Preorder sıralama yöntemi:
     * 1. Mevcut düğümü işleme al (listeye ekle).
     * 2. Mevcut düğümün tüm çocuklarını sırayla gez.
     *
     * Bu metot, rekürsif bir yapıya sahiptir ve her düğüm ziyaret edildiğinde
     * `snapshot` listesine eklenir.
     *
     * @param p Şu anda işlenen düğüm (pozisyon)
     * @param snapshot Preorder sırasına göre düğümlerin biriktirildiği liste
     */

    private void preorderTraversal(Position<E> p, List<Position<E>> snapshot) {
        snapshot.add(p); // Mevcut düğümü listeye ekle
        for (Position<E> child : children(p)) {// Mevcut düğümün tüm çocuklarını sırayla dolaş
            preorderTraversal(child, snapshot); // Her çocuğu rekürsif olarak işle
        }
    }
    /**
     * Ağacın elemanları üzerinde dolaşmak için bir iterator döndürür.
     * Iterator, adım adım düğümleri dolaşmak için kullanılan bir yöntemdir.
     * @return Ağacın elemanlarını içeren bir iterator
     */
    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            private final Iterator<Position<E>> posIterator = positions().iterator();

            @Override
            public boolean hasNext() {
                return posIterator.hasNext();
            }

            @Override
            public E next() {
                return posIterator.next().getElement();
            }
        };
    }
    /**
     * Ağacı girintili bir formatta yazdırır.
     * Her düğüm derinliğine göre noktalama ile gösterilir.
     * Ağacı görüntüleme işlemi için giriş noktasıdır.
     * Rekürsif çalışma yapmaz, rekürsif metodu çağırır.
     * Genel bir ağaç yazdırma işlemi başlatır.
     */
    public void displayTree() {
        if (isEmpty()) {
            System.out.println("Tree is empty!");
            return;
        }
        displayTree(root, 0);
    }
    /**
     * Ağacın düğümlerini rekürsif olarak girintili bir formatta yazdırır.
     *
     * Her düğüm, derinlik bilgisine bağlı olarak nokta (.) ile gösterilir.
     * Bir düğüm ve o düğümün derinlik seviyesini alır.
     * Rekürsif olarak ağacın tüm düğümlerini dolaşır.
     * Yardımcı bir metot, kullanıcı doğrudan çağırmaz.
     *
     * @param node Yazdırılacak düğüm
     * @param depth Düğümün ağacın kökünden itibaren derinliği
     */

    private void displayTree(Node<E> node, int depth) {
        if (node == null) return;// Eğer düğüm null ise işlem yapılmaz
        for (int i = 0; i < depth; i++) System.out.print(". ");// Derinliğe göre noktalama ile girintiyi yazdır
        System.out.println(node.getElement());// Mevcut düğümün elemanını yazdır
        displayTree(node.getFirstChild(), depth + 1); // İlk çocuğu bir sonraki derinlikte yazdır
        displayTree(node.getNextSibling(), depth);// Kardeşi aynı derinlikte yazdır
    }
    /*
    displayTree() ve displayTree(Node<E> node, int depth) metodları aynı işlevselliğe hizmet etse de, birbirinden farklı roller üstlenir.
    displayTree(), ağacı görüntülemek için üst seviye (yüksek seviyeli) bir yöntemdir;
    displayTree(Node<E> node, int depth) ise bu görüntüleme işlemini gerçekleştiren bir yardımcı (alt seviyeli) metottur.
     */

    private Node<E> validate(Position<E> p) {
        if (!(p instanceof Node)) throw new IllegalArgumentException("Invalid position type!");
        Node<E> node = (Node<E>) p;
        if (node.getParent() == null && node != root) throw new IllegalArgumentException("Position does not belong to this tree!");
        return node;
    }
    /**
     * Ağacın detaylı bilgilerini yazdırır.
     * Her düğümün ebeveyn, çocuklar ve kardeş bilgileri gösterilir.
     */
    public void displayTreeWithDetails() {
        if (isEmpty()) {
            System.out.println("Ağaç boş!");
            return;
        }
        displayNodeDetails(root); // Ağacı kökten başlayarak yazdır
    }
    /**
     * Verilen düğümün detaylı bilgilerini yazdırır.
     *
     * Her düğüm için aşağıdaki bilgiler sırasıyla gösterilir:
     * 1. Düğümde saklanan eleman
     * 2. Düğümün ebeveyni (eğer varsa)
     * 3. Düğümün çocukları (eğer varsa)
     * 4. Düğümün kardeşleri (eğer varsa)
     *
     * Metot, önce verilen düğümün bilgilerini yazdırır, ardından sırayla çocuklarını ve kardeşlerini
     * rekürsif olarak dolaşır.
     *
     * @param node Detayları yazdırılacak düğüm
     */

    private void displayNodeDetails(Node<E> node) {
        if (node == null) return; // Eğer düğüm null ise işlem yapılmaz

        // Düğüm bilgilerini yazdır
        System.out.println("Düğüm: " + node.getElement());

        // Ebeveyn bilgisi
        if (node.getParent() != null) {
            System.out.println("  Ebeveyn: " + node.getParent().getElement());// Ebeveyn düğümün elemanını yazdır
        } else {
            System.out.println("  Ebeveyn: Yok (kök düğüm)");// Eğer düğümün ebeveyni yoksa, bu kök düğüm olduğunu belirtir
        }

        // Çocuk bilgisi
        if (node.getFirstChild() != null) {
            System.out.print("  Çocuklar: ");
            Node<E> child = node.getFirstChild();
            while (child != null) { // Tüm çocuk düğümleri sırayla yazdır
                System.out.print(child.getElement() + " ");// Çocuğun elemanını yazdır
                child = child.getNextSibling();// Bir sonraki kardeşe geç
            }
            System.out.println();// Çocukları yazdırdıktan sonra satırı tamamla
        } else { // Eğer düğümün çocuğu yoksa
            System.out.println("  Çocuklar: Yok");
        }

        // Kardeş bilgisi
        if (node.getNextSibling() != null) { // Kardeş düğümün elemanını yazdır
            System.out.println("  Kardeşler: " + node.getNextSibling().getElement());
        } else {// Eğer düğümün kardeşi yoksa
            System.out.println("  Kardeşler: Yok");
        }

        // Çocuklara geçerek detayları yazdır
        displayNodeDetails(node.getFirstChild());

        // Kardeşlere geçerek detayları yazdır
        displayNodeDetails(node.getNextSibling());
    }



}
