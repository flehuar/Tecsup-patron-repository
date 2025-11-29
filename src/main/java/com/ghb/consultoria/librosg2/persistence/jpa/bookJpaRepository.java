package com.ghb.consultoria.librosg2.persistence.jpa;

import com.ghb.consultoria.librosg2.persistence.entity.bookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface bookJpaRepository extends JpaRepository<bookEntity, Long> {
}
