package com.omortega.TechnicalTest.service;

import com.omortega.TechnicalTest.dto.SaleDTO;
import com.omortega.TechnicalTest.exception.NotFoundException;
import com.omortega.TechnicalTest.mapper.Mapper;
import com.omortega.TechnicalTest.model.Sale;
import com.omortega.TechnicalTest.repository.ProductRepository;
import com.omortega.TechnicalTest.repository.SaleRepository;
import com.omortega.TechnicalTest.repository.StoreBranchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SaleService implements ISaleService{
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private SaleRepository saleRepository;
    @Autowired
    private StoreBranchRepository storeBranchRepository;

    @Override
    public List<SaleDTO> listSales() {
        var saleList = saleRepository.findAll();
//        List<SaleDTO> saleDTOList= new ArrayList<>();
//
//        saleList.forEach(sale -> {
//            saleDTOList.add(Mapper.toDTO(sale));
//        });
        return saleList.stream().map(Mapper::toDTO).toList();
    }

    @Override
    public SaleDTO createSale(SaleDTO saleDTO) {
        if(saleDTO==null)throw new RuntimeException("sale must not be null");
        if(saleDTO.getStoreBranchId()==null) throw new RuntimeException("storeBranchId must not be null");
        if(saleDTO.getSalesDetails()==null || saleDTO.getSalesDetails().isEmpty()) throw new RuntimeException("At least one detail must be added");

        var storeBranch = storeBranchRepository.findById(saleDTO.getStoreBranchId()).orElseThrow(() -> new NotFoundException("Store Branch Id not found"));

        Sale sale = Sale.builder()
                .date(saleDTO.getDate())
                .status(saleDTO.getStatus())
                .storeBranch(storeBranch)
                .total(saleDTO.getTotal())
                .build();

        sale.setDetails(saleDTO.getSalesDetails().stream().map(s ->{
            var product = productRepository.findByName(s.getProduct()).orElseThrow(()-> new NotFoundException(s.getProduct() + " product not found"));
            var internSaleDTO = Mapper.toSalesDetails(s);
            internSaleDTO.setProduct(product);
            internSaleDTO.setSale(sale);
            return internSaleDTO;
        }).toList());


        return Mapper.toDTO(saleRepository.save(sale));
    }

    @Override
    public SaleDTO updateSale(Long id, SaleDTO saleDTO) {
        var sale = saleRepository.findById(id).orElseThrow(()-> new NotFoundException("Sale "+ id + " not found"));

        if(saleDTO.getDate()!=null){
         sale.setDate(saleDTO.getDate());
        }
        if(saleDTO.getStatus()!=null){
            sale.setStatus(saleDTO.getStatus());
        }
        if(saleDTO.getTotal()!=null){
            sale.setTotal(saleDTO.getTotal());
        }

        if(saleDTO.getStoreBranchId()!=null){
            var storeBranch = storeBranchRepository.findById(saleDTO.getStoreBranchId()).orElseThrow(()-> new NotFoundException("Sale "+ id + " not found"));
            sale.setStoreBranch(storeBranch);
        }
        return  Mapper.toDTO(saleRepository.save(sale));
    }

    @Override
    public void deleteSale(Long id) {
        if(!saleRepository.existsById(id)){
            throw new NotFoundException("Sale "+ id + " not found");
        }
        saleRepository.deleteById(id);
    }
}
