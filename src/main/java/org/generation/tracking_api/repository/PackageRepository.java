package org.generation.tracking_api.repository;

import org.generation.tracking_api.model.PackageEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PackageRepository extends JpaRepository<PackageEntity, Long> {



} //PackageRepository
