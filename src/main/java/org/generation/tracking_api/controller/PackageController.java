package org.generation.tracking_api.controller;

import org.generation.tracking_api.model.PackageEntity;
import org.generation.tracking_api.service.PackageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/packages")
public class PackageController {
    private final PackageService packageService;

    public PackageController (PackageService packageService){
        this.packageService = packageService;
    }

    @GetMapping
    public List<PackageEntity> getAllPackages(){
        return packageService.getAllPackages();
    }

    @PostMapping
    public PackageEntity createPackage (@RequestBody PackageEntity packageEntity) {
        return packageService.createPackage(packageEntity);
    }

    @PutMapping("/{id}")
    public PackageEntity updatePackage(
            @PathVariable Long id,
            @RequestBody PackageEntity packageEntity
    ) {
        return packageService.updatePackage(id, packageEntity);
    }

    @DeleteMapping("/{id}")
    public void deletePackage (@PathVariable Long id) {
        packageService.deletePackage(id);
    }


} //PackageController class
