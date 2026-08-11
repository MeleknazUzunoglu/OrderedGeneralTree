/**
 * Position arayüzü, bir düğümün pozisyonunu ve bu düğümle ilişkili elemanı temsil eder.
 * Bu arayüz, ağaç veri yapılarında her düğümün elemanını almak için temel bir yapı sağlar.
 *
 * @param <E> Düğümün tutacağı elemanın türü
 */
public interface Position<E> {

    /**
     * Düğümün elemanını döndürür.
     *
     * @return Düğümde saklanan eleman
     */
    E getElement();
}
