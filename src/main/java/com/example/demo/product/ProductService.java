package com.example.demo.product;

import com.example.demo.product.exception.BusinessException;
import com.example.demo.product.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> findAll() {
        return productRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProductResponseDTO findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return toResponseDTO(product);
    }

    @Transactional
    public ProductResponseDTO create(ProductRequestDTO requestDTO) {
        if (productRepository.existsBySku(requestDTO.getSku())) {
            throw new BusinessException("SKU already exists: " + requestDTO.getSku());
        }

        Product product = toEntity(requestDTO);
        product.setId(null);
        product.setStatus(requestDTO.getStatus() != null ? requestDTO.getStatus() : false);

        Product saved = productRepository.save(product);
        return toResponseDTO(saved);
    }

    @Transactional
    public ProductResponseDTO update(Long id, ProductRequestDTO requestDTO) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        if (!existing.getSku().equals(requestDTO.getSku())
                && productRepository.existsBySku(requestDTO.getSku())) {
            throw new BusinessException("SKU already exists: " + requestDTO.getSku());
        }

        existing.setName(requestDTO.getName());
        existing.setDescription(requestDTO.getDescription());
        existing.setPrice(requestDTO.getPrice());
        existing.setSku(requestDTO.getSku());
        existing.setCategory(requestDTO.getCategory());
        if (requestDTO.getStatus() != null) {
            existing.setStatus(requestDTO.getStatus());
        }

        Product updated = productRepository.save(existing);
        return toResponseDTO(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    private Product toEntity(ProductRequestDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setSku(dto.getSku());
        product.setCategory(dto.getCategory());
        product.setStatus(dto.getStatus() != null ? dto.getStatus() : false);
        return product;
    }

    private ProductResponseDTO toResponseDTO(Product product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getSku(),
                product.getCategory(),
                product.isStatus()
        );
    }
}