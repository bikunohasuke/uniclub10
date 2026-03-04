package com.example.uniclub10.services.imp;

import com.example.uniclub10.dto.ProductDTO;
import com.example.uniclub10.entity.Color;
import com.example.uniclub10.entity.Product;
import com.example.uniclub10.entity.Size;
import com.example.uniclub10.entity.Variant;
import com.example.uniclub10.exceptions.InsertUpdateException;
import com.example.uniclub10.mapper.ProductMapper;
import com.example.uniclub10.repository.ProductRepository;
import com.example.uniclub10.repository.VariantRepository;
import com.example.uniclub10.request.InsertProductRequest;
import com.example.uniclub10.services.FileServices;
import com.example.uniclub10.services.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductServicesImp implements ProductServices {

    @Autowired
    private FileServices fileServices;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private VariantRepository variantRepository;

    @Transactional // Transactional sẽ roll back khi có lỗi liên quan đến RuntimeException
    @Override
    public void insertProduct(InsertProductRequest productRequest) {
        try {
            fileServices.save(productRequest.getFile());

            Product product = new Product();
            product.setName(productRequest.getName());
            product.setDescription(productRequest.getDescription());
            product.setPrice(productRequest.getPrice());

            Product productInserted = productRepository.save(product);
            Variant variant = new Variant();
            variant.setProduct(productInserted);

            Color color = new Color();
            color.setId(productRequest.getIdColor());
            variant.setColor(color);

            Size size = new Size();
            size.setId(productRequest.getIdSize());
            variant.setSize(size);

            variant.setImages(productRequest.getFile().getOriginalFilename());

            variantRepository.save(variant);

        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
            throw new InsertUpdateException(e.getMessage());
        }

    }

    @Override
    public Page<ProductDTO> getAllProduct(int pageNumber, int pageSize) {
        Pageable page = PageRequest.of(pageNumber, pageSize);
        return productRepository.findAll(page)
                .map(ProductMapper::toProductDTO);
    }

    @Cacheable("product")
    @Override
    public List<ProductDTO> getAllProductNoPaging() {

        return productRepository.findAll().stream()
                .map(ProductMapper::toProductDTO).toList();
    }


}
