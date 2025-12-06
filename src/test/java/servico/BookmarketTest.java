package servico;

import dominio.Book;
import dominio.Stock;

import java.util.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author INF329
 */
public class BookmarketTest {

    public BookmarketTest() {
    }

    @BeforeClass
    public static void setUpClass() {
    }

    @AfterClass
    public static void tearDownClass() {
    }

    @Before
    /**
     * É necessário popular a Bookstore para realização dos testes.
     *
     * Criamos 5 Bookstores dentro do Bookmarket para validar o bestseller,
     * populando cada instância do Bookstore com dados diferentes, garantindo
     * assim o funcionamento correto dos métodos do bestseller.
     */
    public void setUp() {
        long seed = 0;
        long now = System.currentTimeMillis();

        int items = 500;
        int customers = 1000;
        int addresses = 1000;
        int authors = 1000;
        int orders = 1000;

        Bookstore.populate(seed, now, items, customers, addresses, authors);

        Bookstore[] bookstores = new Bookstore[5];

        for (int i = 0; i < 5; i++) {
            Bookstore bookstore = new Bookstore(i);
            bookstore.createCart(0);

            /**
             * Adicionamos este loop para adicionar todos os livros ao estoque
             * com preço 1 desta forma prevenimos exceptions em métodos que
             * adiciona livros aleatoriamente no carrinho
             */
            for (int j = 0; j < items; j++) {
                //bookstore.updateStock(j, 1);
            }

            bookstores[i] = bookstore;
        }

        Bookmarket.init(0, bookstores);
        Bookmarket.populate(items, customers, addresses, authors, orders);
    }

    @After
    public void tearDown() {
    }

    /**
     * Test of getPriceBookRecommendationByUsers method, of class Bookmarket.
     */
    @Test
    public void testGetPriceBookRecommendationByUsers() {
        System.out.println("getPriceBookRecommendationByUsers");

    }

    /**
     * Test of getPriceBookRecommendationByUsers method, of class Bookmarket.
     */
    @Test
    public void testGetStocksRecommendationByUsers() {
        System.out.println("getStocksRecommendationByUsers");
    }

    @Test
    public void testGetBestSellersSort() {
        System.out.println("getBestSellersBySubject");

        // picks a random book
        Book book = Bookmarket.getABookAnyBook();

        // computes the bestsellers by bookstore
        Map<Book, Set<Stock>> bestSelletsByBookstoreMap = Bookmarket.getBestSellers(book.getSubject());

        // asserts the list of stock items is sorted by ascending cost
        bestSelletsByBookstoreMap.forEach((bookKey, stockItems) -> {
            List<Stock> originalStockItemsList = new ArrayList<>(stockItems);
            List<Stock> sortedStockItemsList = new ArrayList<>(stockItems);
            sortedStockItemsList.sort(Comparator.comparing(Stock::getCost));

            assertEquals("Best sellers must me ordered by ascending stock cost", sortedStockItemsList, originalStockItemsList);
        });
    }

    @Test
    public void testGetBestSellersBySubject() {
        System.out.println("getBestSellersOnlySubject");

        // pick a sample book and its subject
        Book sample = Bookmarket.getABookAnyBook();
        Map<Book, Set<Stock>> result = Bookmarket.getBestSellers(sample.getSubject());

        // assert every returned Book key belongs to the requested subject
        result.keySet().forEach(bk -> assertEquals("Returned book must have the requested subject", sample.getSubject(), bk.getSubject()));
    }

    @Test
    public void testGetBestSellersTop50Limit() {
        System.out.println("getBestSellersTop50Limit");

        // pick a sample book and its subject
        Book sample = Bookmarket.getABookAnyBook();
        Map<Book, Set<Stock>> result = Bookmarket.getBestSellers(sample.getSubject());

        // assert getBestSellers returns no more than 50 books
        assertTrue("getBestSellers must return at most 50 books", result.size() <= 50);
    }

}
