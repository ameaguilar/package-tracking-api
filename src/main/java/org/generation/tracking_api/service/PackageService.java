package org.generation.tracking_api.service;


import org.generation.tracking_api.repository.PackageRepository;
import org.generation.tracking_api.model.PackageEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PackageService {
    private final PackageRepository packageRepository;

    public PackageService(PackageRepository packageRepository) {
        this.packageRepository = packageRepository;
    } //

    public List<PackageEntity> getAllPackages() {
        return packageRepository.findAll();
    } //devuelve lista de paquetes

    public PackageEntity createPackage (PackageEntity packageEntity) {
        return packageRepository.save(packageEntity);
    } // createPackage

    public void deletePackage (Long id) {
        packageRepository.deleteById(id);
    } //deletePackage

    public PackageEntity getPackageById(Long id) {
        return packageRepository.findById(id)
                .orElseThrow( () ->
                        new RuntimeException("Paquete no encontrado"));
    } // getById

    public PackageEntity updatePackage (Long id, PackageEntity packageData) {

        PackageEntity existingPackage = getPackageById(id);

        existingPackage.setTrackingNumber(packageData.getTrackingNumber());
        existingPackage.setRecipient(packageData.getRecipient());
        existingPackage.setAddress(packageData.getAddress());
        existingPackage.setStatus(packageData.getStatus());

        return packageRepository.save(existingPackage);

    }//updatePackage



} //PackageService class
