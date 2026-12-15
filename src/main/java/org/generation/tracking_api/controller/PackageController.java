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
    } //getAllPackages

    @GetMapping("/{id}") //@GetMapping conecta una ruta o URL específica con un metodo de tu controlador para manejar peticiones HTTP GET,
    public  PackageEntity getPackageById (@PathVariable Long id) { //@Pathvariable: extrae un valor que viene directamente dentro de la ruta de la URL y lo pasa como parámetro a un método de tu controlador
        return packageService.getPackageById(id);
    } //getPackageById


    @PostMapping
    public PackageEntity createPackage (@RequestBody PackageEntity packageEntity) {
        return packageService.createPackage(packageEntity);
    } //createPackage

    @PutMapping("/{id}")
    public PackageEntity updatePackage(
            @PathVariable Long id,
            @RequestBody PackageEntity packageEntity //@RequestBody: toma el cuerpo (body) de una petición HTTP entrante (por lo general un JSON) y lo convierte automáticamente en un objeto Java para que lo uses en tu controlador
    ) {
        return packageService.updatePackage(id, packageEntity);
    } //UpdatePackage

    @DeleteMapping("/{id}")
    public void deletePackage (@PathVariable Long id) {

        packageService.deletePackage(id);
    } //deletePackage


} //PackageController class
