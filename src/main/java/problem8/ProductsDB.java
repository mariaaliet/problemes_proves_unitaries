package problem8;

public interface ProductsDB {
    ProductDTO getProduct(String productID) throws DoesNotExistException;
}
