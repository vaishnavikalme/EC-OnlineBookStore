package com.nt.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.Entity.FilesEntity;
@Repository
public interface FileRepo extends JpaRepository<FilesEntity, Long> {

}
