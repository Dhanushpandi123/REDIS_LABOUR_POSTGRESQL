package com.labourmgnt.labourmgnt.service;

import com.labourmgnt.labourmgnt.dto.LabourDTO;
import com.labourmgnt.labourmgnt.entities.LabourEntities;
import com.labourmgnt.labourmgnt.repository.LabourRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LabourService {
    private  final LabourRepository labourRepository;
    @CacheEvict(value = {"labour","labourAll"},allEntries = true)
    public LabourDTO add(LabourDTO labourDTO){
        LabourEntities labourEntities = LabourEntities.builder()
                .name(labourDTO.getName())
                .email(labourDTO.getEmail())
                .build();
        LabourEntities savedEntity = labourRepository.save(labourEntities);
        return LabourDTO.builder()
                .id(savedEntity.getId())
                .name(savedEntity.getName())
                .email(savedEntity.getEmail())
                .build();
    }
    @Cacheable(value = "labour" , key = "#id")
    public LabourDTO get(Long id) {
        LabourEntities labourEntities =labourRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"labour not found"));
        return LabourDTO.builder()
                .id(labourEntities.getId())
                .name(labourEntities.getName())
                .email(labourEntities.getEmail())
                .build();
    }
    @Cacheable(value = "labourAll")
    public List<LabourEntities> getALL(){
        return labourRepository.findAll();

    }
    @CacheEvict(value = {"labour","labourAll"},allEntries = true)
    public LabourDTO update(Long id, LabourDTO labourDTO) {
        LabourEntities labourEntities = labourRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"labour not found"));
        labourEntities.setName(labourDTO.getName());
        labourEntities.setEmail(labourDTO.getEmail());

        LabourEntities updatedEntity = labourRepository.save(labourEntities);

        return LabourDTO.builder()
                .id(updatedEntity.getId())
                .name(updatedEntity.getName())
                .email(updatedEntity.getEmail())
                .build();
    }

    @CacheEvict(value = {"labour","labourAll"},allEntries = true)
    public String delete(Long id){
        LabourEntities labourEntities = labourRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"labour not found"));
        labourRepository.delete(labourEntities);
        return "Deleted sucessfully";
    }

}
