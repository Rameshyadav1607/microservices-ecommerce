package com.sriram.ecommerce.product.service;

import com.sriram.ecommerce.product.domain.BrandDomain;
import com.sriram.ecommerce.product.model.Brand;
import com.sriram.ecommerce.product.model.SubCategory;
import com.sriram.ecommerce.product.repositoty.BrandRepository;
import com.sriram.ecommerce.product.repositoty.SubCategoryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class BrandService {
    @Autowired
    private BrandRepository brandRepository;
    @Autowired
    private SubCategoryRepository subCategoryRepository;
    private static  final Logger LOGGER= LoggerFactory.getLogger(BrandService.class);

    public void saveOrUpdateBrand(String brandName,String brandDescription,Integer subCategoryId) {
        Brand brand= brandRepository.findByBrandName(brandName);
        SubCategory subCategory = subCategoryRepository.findBySubCategoryId(subCategoryId)
                .orElseThrow( () ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,"subCategory Not found :" + subCategoryId));

        if (brand != null) {
            brand.setupdatedDate(LocalDateTime.now());
        } else {
            brand = new Brand();
            brand.setcreatedDate(LocalDateTime.now());
        }
        brand.setBrandName(brandName);
        brand.setDescription(brandDescription);
        brand.setSubCategory(subCategory);
        brandRepository.save(brand);

        System.out.println("brand insert or updated");

    }

    public String deleteBrand(Integer brandID) {
        boolean isPrasent = brandRepository.existsById(brandID);
        if(isPrasent){
            brandRepository.deleteById(brandID);
            return "brand deleted";
        }
        return  "brand id not found";
    }

    @Cacheable(value = "brands")
    public List<BrandDomain> getAllBrands() {
        LOGGER.info("Fetching ALL brands from DATABASE");
        List<Brand> all = brandRepository.findAll();
        return all.stream().map(brand -> {
            BrandDomain dto = new BrandDomain();
            BeanUtils.copyProperties(brand, dto);
            return dto;
        }).collect(Collectors.toList());
    }
    @Cacheable(value = "brandsNames", key = "'ALL'")
    public List<String> getAllBrandNames() {
        LOGGER.info("Fetching ALL brand names from DATABASE");
            return   brandRepository.findAllBrandNames();
    }
}
