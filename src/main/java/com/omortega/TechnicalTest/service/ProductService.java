package com.omortega.TechnicalTest.service;

import com.omortega.TechnicalTest.dto.ProductDTO;
import com.omortega.TechnicalTest.exception.NotFoundException;
import com.omortega.TechnicalTest.mapper.Mapper;
import com.omortega.TechnicalTest.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService{
    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductDTO> listProducts() {
        return  productRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductDTO createProduct(ProductDTO productDTO) {
        var product = Mapper.toProduct(productDTO);

        return Mapper.toDTO(productRepository.save(product));
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        var product = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product " + id + " not found"));

        product.setName(productDTO.getName());
        product.setCategory(productDTO.getCategory());
        product.setQuantity(productDTO.getQuantity());
        product.setPrice(product.getPrice());

        return Mapper.toDTO(productRepository.save(product));


    }

    @Override
    public void deleteProduct(Long id) {
        if(!productRepository.existsById(id)){
            throw new NotFoundException("Product " + id + " not found");
        }
        productRepository.deleteById(id);

    }
}
