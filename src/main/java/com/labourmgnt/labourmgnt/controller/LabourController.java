package com.labourmgnt.labourmgnt.controller;

import com.labourmgnt.labourmgnt.dto.LabourDTO;
import com.labourmgnt.labourmgnt.entities.LabourEntities;
import com.labourmgnt.labourmgnt.service.LabourService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/labour")
@RequiredArgsConstructor
public class LabourController {
    private final LabourService labourService;

    @PostMapping("/add")
    public LabourDTO add(@RequestBody LabourDTO labourDTO) {
        return labourService.add(labourDTO);
    }
    @GetMapping("/get/{id}")
    public LabourDTO get(@PathVariable  Long id) {
        return labourService.get(id);
    }

    @GetMapping("/getAll")
    public List<LabourEntities> getAll(){
        return labourService.getALL();
    }
    @PutMapping("/update/{id}")
    public LabourDTO update(@PathVariable Long id,@RequestBody LabourDTO labourDTO){
        return labourService.update(id,labourDTO);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        return labourService.delete(id);
    }
}
