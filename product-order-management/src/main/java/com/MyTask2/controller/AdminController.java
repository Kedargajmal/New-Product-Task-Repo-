package com.MyTask2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.MyTask2.entity.Product;
import com.MyTask2.service.ProductService;

@RestController
@RequestMapping("/admin")
public class AdminController
{
    @Autowired
    private ProductService productService;

    // ✅ Add new product
    @PostMapping("/product")
    public Product addProduct(@RequestBody Product product)
    {
        return productService.addProduct(product);
    }

    // ✅ Update product price and quantity (RequestBody)
    @PutMapping("/product/update")
    public Product updateProduct(@RequestBody Product product)
    {
        return productService.updateProduct(product);
    }

    // ✅ Enable / Disable product
    @PutMapping("/product/status")
    public Product enableDisableProduct(@RequestBody Product product)
    {
        return productService.updateProductStatus(product);
    }
}
