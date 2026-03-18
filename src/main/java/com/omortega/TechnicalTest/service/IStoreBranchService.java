package com.omortega.TechnicalTest.service;

import com.omortega.TechnicalTest.dto.StoreBranchDTO;

import java.util.List;

public interface IStoreBranchService {
    List<StoreBranchDTO> listStoreBranches();
    StoreBranchDTO createStoreBranch(StoreBranchDTO storeBranchDTO);
    StoreBranchDTO updateStoreBranch(Long id, StoreBranchDTO storeBranchDTO);
    void deleteStoreBranch(Long id);
}
