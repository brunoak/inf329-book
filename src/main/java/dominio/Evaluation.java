package dominio;

import java.io.Serializable;

/**
 * Represents a rating given by a customer to a specific book.
 * <p>
 * This entity is fundamental to the Recommendation System as it stores
 * explicit user preferences. Ratings range from 0 (terrible) to 5 (excellent).
 * <img src="./doc-files/Evaluation.png" alt="Bookmarket">
 * <br><a href="./doc-files/Evaluation.html"> code </a>
 **@author Leonardo Henrique
 * @version 1.0
 */

public class Evaluation implements Serializable{

   private static final long serialVersionUID = 1L;

   /** Unique identifier of the customer who provided the rating. */
   private final int customerId;

   /** Unique identifier of the book being rated. */
   private final int bookId;

   /** The rating score assigned to the book (0-5). */
   private final int rating;

   /**
    * Creates a new evaluation with rating validation.
    *
    * @param customerId The ID of the customer providing the rating.
    * @param bookId The ID of the book being rated.
    * @param rating The rating score (must be between 0 and 5).
    * @throws IllegalArgumentException If the rating is not within the 0-5 range.
    */
   public Evaluation(int customerId, int bookId, int rating) {
      if (rating < 0 || rating > 5) {
         throw new IllegalArgumentException("Rating must be between 0 and 5");
      }
      

      this.customerId = customerId;
      this.bookId = bookId;
      this.rating = rating;
   }

   /**
    * Gets the customer ID.
    * @return The integer ID of the customer.
    */
   public int getCustomerId() {
      return customerId;
   }

   /**
    * Gets the book ID.
    * @return The integer ID of the book.
    */
   public int getBookId() {
      return bookId;
   }

   /**
    * Gets the rating score.
    * @return An integer between 0 and 5.
    */
   public int getRating() {
      return rating;
   }
}
