package com.MyTask2.service;

import java.util.List;

import com.MyTask2.entity.Product;
import com.MyTask2.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService
{
    @Autowired
    private ProductRepository productRepository;



    // ✅ Add product
    public Product addProduct(Product product)
    {
        product.setId(null); // force insert
        return productRepository.save(product);
    }

    // ✅ View all products
    public List<Product> getAllProducts()
    {
        return productRepository.findAll();
    }

    // ✅ Get product by id
    public Product getProductById(Integer id)
    {
        return productRepository.findById(id).orElse(null);
    }

    // ✅ Update price & quantity using RequestBody
    public Product updateProduct(Product updatedProduct)
    {
        Product existingProduct =
                productRepository.findById(updatedProduct.getId()).orElse(null);

        if (existingProduct == null)
        {
            return null;
        }

        if (updatedProduct.getPrice() != null)
        {
            existingProduct.setPrice(updatedProduct.getPrice());
        }

        if (updatedProduct.getQuantity() != null)
        {
            existingProduct.setQuantity(updatedProduct.getQuantity());
        }

        return productRepository.save(existingProduct);
    }

    public Product updateProductStatus(Product product)
    {
        Product existingProduct =
                productRepository.findById(product.getId()).orElse(null);

        if (existingProduct == null)
        {
            return null;
        }

        existingProduct.setEnabled(product.getEnabled());

        return productRepository.save(existingProduct);
    }

}
