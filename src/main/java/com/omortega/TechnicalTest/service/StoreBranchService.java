package com.omortega.TechnicalTest.service;

import com.omortega.TechnicalTest.dto.StoreBranchDTO;
import com.omortega.TechnicalTest.exception.NotFoundException;
import com.omortega.TechnicalTest.mapper.Mapper;
import com.omortega.TechnicalTest.model.StoreBranch;
import com.omortega.TechnicalTest.repository.StoreBranchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StoreBranchService implements IStoreBranchService{


    private StoreBranchRepository storeBranchRepository;

    @Autowired
    public StoreBranchService(StoreBranchRepository storeBranchRepository){
       this.storeBranchRepository=storeBranchRepository;
    }

    @Override
    public List<StoreBranchDTO> listStoreBranches() {
        return storeBranchRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public StoreBranchDTO createStoreBranch(StoreBranchDTO storeBranchDTO) {
        var storeBranch = Mapper.toStoreBranch(storeBranchDTO);
        return Mapper.toDTO(storeBranchRepository.save(storeBranch));
    }

    @Override
    public StoreBranchDTO updateStoreBranch(Long id, StoreBranchDTO storeBranchDTO) {
        var storeBranch = storeBranchRepository.findById(id).orElseThrow(() -> new NotFoundException("Store Branch "+ id + " not found"));

        storeBranch.setName(storeBranchDTO.getName());
        storeBranch.setAddress(storeBranchDTO.getAddress());

        return Mapper.toDTO(storeBranchRepository.save(storeBranch));
    }

    @Override
    public void deleteStoreBranch(Long id) {
        if(!storeBranchRepository.existsById(id)){
           throw new NotFoundException("Store Branch "+ id + " not found");
        }
        storeBranchRepository.deleteById(id);
    }
}
