/**
 * Node sınıfı, bir düğümü (pozisyonu) temsil eder ve ağacın yapı taşını oluşturur.
 *
 * Her düğüm:
 * - Bir eleman (element) saklar.
 * - Ebeveyn düğümünü (parent) referans olarak tutar.
 * - İlk çocuğunu (firstChild) referans olarak tutar.
 * - Kendisinden sonra gelen kardeş düğümünü (nextSibling) referans olarak tutar.
 *
 * @param <E> Düğümde saklanacak elemanın türü
 */
public class Node<E> implements Position<E> {

    // Düğümün sakladığı eleman
    private E element;

    // Ebeveyn düğüm
    private Node<E> parent;

    // İlk çocuk düğüm
    private Node<E> firstChild;

    // Kendisinden sonraki kardeş düğüm
    private Node<E> nextSibling;

    /**
     * Node sınıfı için bir kurucu.
     * Verilen parametrelere göre düğüm oluşturur.
     *
     * @param element Düğümde saklanacak eleman
     * @param parent Düğümün ebeveyni (null olabilir)
     * @param firstChild Düğümün ilk çocuğu (null olabilir)
     * @param nextSibling Düğümün sonraki kardeşi (null olabilir)
     */
    public Node(E element, Node<E> parent, Node<E> firstChild, Node<E> nextSibling) {
        this.element = element;          // Düğümde saklanacak eleman
        this.parent = parent;            // Düğümün ebeveyni
        this.firstChild = firstChild;    // İlk çocuk düğüm
        this.nextSibling = nextSibling;  // Kardeş düğüm
    }

    /**
     * Düğümde saklanan elemanı döndürür.
     *
     * @return Düğümde saklanan eleman
     */
    public E getElement() {
        return element;
    }

    /**
     * Düğümün ebeveynini döndürür.
     *
     * @return Düğümün ebeveyni
     */
    public Node<E> getParent() {
        return parent;
    }

    /**
     * Düğümün ebeveynini ayarlar.
     *
     * @param parent Yeni ebeveyn düğüm
     */
    public void setParent(Node<E> parent) {
        this.parent = parent;
    }

    /**
     * Düğümün ilk çocuğunu döndürür.
     *
     * @return İlk çocuk düğüm (yoksa null döner)
     */
    public Node<E> getFirstChild() {
        return firstChild;
    }

    /**
     * Düğümün ilk çocuğunu ayarlar.
     *
     * @param firstChild Yeni ilk çocuk düğüm
     */
    public void setFirstChild(Node<E> firstChild) {
        this.firstChild = firstChild;
    }

    /**
     * Düğümün bir sonraki kardeşini döndürür.
     *
     * @return Sonraki kardeş düğüm (yoksa null döner)
     */
    public Node<E> getNextSibling() {
        return nextSibling;
    }

    /**
     * Düğümün bir sonraki kardeşini ayarlar.
     *
     * @param nextSibling Yeni sonraki kardeş düğüm
     */
    public void setNextSibling(Node<E> nextSibling) {
        this.nextSibling = nextSibling;
    }
    /**
     * Düğümün elemanını günceller.
     * @param element Yeni eleman
     */
    public void setElement(E element) {
        this.element = element;
    }
}
