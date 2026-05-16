package com.amigoscode;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class SoftwareEngineerService {
    private final SoftwareEngineerRepository softwareEngineerRepository;
    SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }
    public List<SoftwareEngineer> getAllSoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }
    public SoftwareEngineer getSoftwareEngineerById(Integer id) {
        return softwareEngineerRepository.findById(id).orElseThrow(()-> new IllegalStateException(id +"not found."));
    }
    public void insertSoftwareEngineer(SoftwareEngineer softwareEngineer) {
        softwareEngineerRepository.save(softwareEngineer);
    }
    public void deleteSoftwareEngineerById(Integer id) {
        softwareEngineerRepository.deleteById(id);
    }
    public void updateSoftwareEngineerById(Integer id, SoftwareEngineer softwareEngineer) {
        SoftwareEngineer oldCopySoftwareEngineer = softwareEngineerRepository.findById(id).orElseThrow(()-> new IllegalStateException(id +"not found."));
        oldCopySoftwareEngineer.setName(softwareEngineer.getName());
        oldCopySoftwareEngineer.setTechStack(softwareEngineer.getTechStack());
        softwareEngineerRepository.save(oldCopySoftwareEngineer);
    }
}
