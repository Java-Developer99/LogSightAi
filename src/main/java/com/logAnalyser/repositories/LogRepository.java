package com.logAnalyser.repositories;

import com.logAnalyser.entities.Log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LogRepository extends JpaRepository<Log,Long> {

    Optional<Log> findByErrorHash(String errorHash);
}
