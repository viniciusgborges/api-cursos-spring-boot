package br.com.vgbtech.api_cursos.modules.courses.entities;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface CoursesRepository extends JpaRepository<CoursesEntity, UUID>, JpaSpecificationExecutor<CoursesEntity> {
    Optional<CoursesEntity> findByName(String name);
}
