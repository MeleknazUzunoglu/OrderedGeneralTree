import java.util.Iterator;

/**
 * Bir ağaç yapısını temsil eden arayüz.
 * Bu arayüz, bir ağacın düğümleri üzerinde işlem yapmak için gerekli metotları tanımlar.
 *
 * Ağaç veri yapısında düğümler herhangi bir sayıda çocuk düğüme sahip olabilir.
 *
 * @param <E> Ağacın düğümlerinde saklanan elemanların türü
 */
public interface Tree<E> extends Iterable<E> {

    /**
     * Ağacın kök düğümünü döndürür (eğer ağaç boşsa null döner).
     *
     * @return Ağacın kök düğümünün pozisyonu (veya null, eğer ağaç boşsa)
     */
    Position<E> root();

    /**
     * Verilen düğümün ebeveynini döndürür (eğer düğüm kökse null döner).
     *
     * @param p Ağacın geçerli bir pozisyonu
     * @return Verilen düğümün ebeveyni (veya null, eğer düğüm kökse)
     * @throws IllegalArgumentException Eğer p ağacın geçerli bir pozisyonu değilse fırlatılır.
     */
    Position<E> parent(Position<E> p) throws IllegalArgumentException;

    /**
     * Verilen düğümün çocuklarını temsil eden pozisyonların bir iterable koleksiyonunu döndürür.
     *
     * @param p Ağacın geçerli bir pozisyonu
     * @return Verilen düğümün çocuklarının pozisyonlarını içeren bir iterable koleksiyon
     * @throws IllegalArgumentException Eğer p ağacın geçerli bir pozisyonu değilse fırlatılır.
     */
    Iterable<Position<E>> children(Position<E> p) throws IllegalArgumentException;

    /**
     * Verilen düğümün çocuk sayısını döndürür.
     *
     * @param p Ağacın geçerli bir pozisyonu
     * @return Verilen düğümün çocuklarının sayısı
     * @throws IllegalArgumentException Eğer p ağacın geçerli bir pozisyonu değilse fırlatılır.
     */
    int numChildren(Position<E> p) throws IllegalArgumentException;

    /**
     * Verilen düğümün iç düğüm olup olmadığını kontrol eder.
     * İç düğümler en az bir çocuğa sahiptir.
     *
     * @param p Ağacın geçerli bir pozisyonu
     * @return true, eğer düğüm iç düğümse; false, aksi takdirde
     * @throws IllegalArgumentException Eğer p ağacın geçerli bir pozisyonu değilse fırlatılır.
     */
    boolean isInternal(Position<E> p) throws IllegalArgumentException;

    /**
     * Verilen düğümün yaprak düğüm (external) olup olmadığını kontrol eder.
     * Yaprak düğümler hiçbir çocuğa sahip değildir.
     *
     * @param p Ağacın geçerli bir pozisyonu
     * @return true, eğer düğüm yaprak düğümse; false, aksi takdirde
     * @throws IllegalArgumentException Eğer p ağacın geçerli bir pozisyonu değilse fırlatılır.
     */
    boolean isExternal(Position<E> p) throws IllegalArgumentException;

    /**
     * Verilen düğümün kök olup olmadığını kontrol eder.
     *
     * @param p Ağacın geçerli bir pozisyonu
     * @return true, eğer düğüm kökse; false, aksi takdirde
     * @throws IllegalArgumentException Eğer p ağacın geçerli bir pozisyonu değilse fırlatılır.
     */
    boolean isRoot(Position<E> p) throws IllegalArgumentException;

    /**
     * Ağacın toplam düğüm sayısını döndürür.
     *
     * @return Ağacın toplam düğüm sayısı
     */
    int size();

    /**
     * Ağacın boş olup olmadığını kontrol eder.
     *
     * @return true, eğer ağaç boşsa; false, aksi takdirde
     */
    boolean isEmpty();

    /**
     * Ağacın sakladığı elemanlar üzerinde dolaşmak için bir iterator döndürür.
     *
     * @return Ağacın elemanlarını içeren bir iterator
     */
    Iterator<E> iterator();

    /**
     * Ağacın tüm pozisyonlarını içeren bir iterable koleksiyon döndürür.
     *
     * @return Ağacın pozisyonlarını içeren bir iterable koleksiyon
     */
    Iterable<Position<E>> positions();
}
