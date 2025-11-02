package step08_04.abstraction;

import java.util.ArrayList;

import step08_02.encapsulation.ProductDTO;

public interface ProductService {
	
	public void createProduct(ProductDTO productDTO);
	public void updateProduct(ProductDTO productDTO);
	public void deleteProduct(long productId);
	public ArrayList<ProductDTO> getProductList();
	public ProductDTO getProductDetail(long productId);
	
}
