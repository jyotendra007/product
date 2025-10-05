package com.jk.product.controller;

import com.jk.product.entity.Product;
import com.jk.product.repo.ProductRepo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.apache.commons.text.similarity.LevenshteinDistance;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepo productRepository;

    public ProductController(ProductRepo productRepository) {
        this.productRepository = productRepository;
    }

    @Operation(summary = "Fetch all products", description = "Returns the list of all available products")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List fetched successfully"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    @GetMapping
    public List<Product> getAllProducts() {
        List<Product> result = productRepository.findAll();
        System.out.println("size: "+result.size());
        return result;
    }

//    //traditional
//    @GetMapping("/name/{name}")
//    public List<Product> getAllProductsByName(@PathVariable String name) {
//        List<Product> result = productRepository.getProductByName(name);
//        System.out.println("size: "+result.size());
//        return result;
//    }
//
//    //using like
//    @GetMapping("/like/{name}")
//    public List<Product> getAllProductsLikeName(@PathVariable String name) {
//        List<Product> result = productRepository.getProductLikeName(name);
//        System.out.println("size: "+result.size());
//        return result;
//    }
//
//    //LevenshteinDistance
//    @GetMapping("/get/{name}")
//    public List<Product> fuzzySearchByName(@PathVariable String name) {
//        List<Product> allProducts = productRepository.findAll();
//        LevenshteinDistance distance = new LevenshteinDistance();
//
//        List<Product> result =  allProducts.stream()
//                                        .filter(product -> {
//                                            String productName = product.getName().toLowerCase();
//                                            String inputName = name.toLowerCase();
//                                            int dist = distance.apply(productName, inputName);
//                                            return dist <= 10 || productName.contains(inputName);
//                                        })
//                                        .toList();
//
//        System.out.println("size: "+result.size());
//        return result;
//    }
//
//    @PostMapping
//    public Product createProduct(@RequestBody Product product) {
//        return productRepository.save(product);
//    }

    @Operation(
            summary = "Fetch product by ID",
            description = "Retrieves a single product based on the provided product ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product fetched successfully"),
            @ApiResponse(responseCode = "404", description = "Product not found"),
//            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

//    @PutMapping("/{id}")
//    public Product updateProduct(@PathVariable Long id, @RequestBody Product updatedProduct) {
//        return productRepository.findById(id).map(product -> {
//            product.setName(updatedProduct.getName());
//            product.setDescription(updatedProduct.getDescription());
//            product.setLocation(updatedProduct.getLocation());
//            return productRepository.save(product);
//        }).orElseThrow(() -> new RuntimeException("Product not found"));
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteProduct(@PathVariable Long id) {
//        productRepository.deleteById(id);
//    }
//
//    @GetMapping("/hybrid/{name}")
//    public List<Product> hybridSearchByName(@PathVariable String name) {
//        // Step 1: Try exact match
//        List<Product> result = productRepository.getProductByName(name);
//
//        // If no exact match is found, try LIKE search
//        if (result.isEmpty()) {
//            System.out.println("like");
//            result = productRepository.getProductLikeName(name);
//        }
//
//        // If no results from both exact match and LIKE search, fall back to fuzzy search
//        if (result.isEmpty()) {
//            System.out.println("fuzzy");
//            result = fuzzySearchByLevenshtein(name);
//        }
//
//        System.out.println("size: "+result.size());
//        return result;
//    }
//
//    private List<Product> fuzzySearchByLevenshtein(String name) {
//        List<Product> allProducts = productRepository.findAll();
//        LevenshteinDistance distance = new LevenshteinDistance();
//
//        // Perform fuzzy search using Levenshtein distance (limit to small distance, e.g., <= 8)
//        return allProducts.stream()
//                .filter(product -> {
//                    String productName = product.getName().toLowerCase();
//                    String inputName = name.toLowerCase();
//                    int dist = distance.apply(productName, inputName);
//                    return dist <= 8 || productName.contains(inputName);
//                })
//                .collect(Collectors.toList());
//    }

}
