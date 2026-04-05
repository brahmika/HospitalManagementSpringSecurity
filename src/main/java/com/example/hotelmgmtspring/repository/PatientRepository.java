package com.example.hotelmgmtspring.repository;
import com.example.hotelmgmtspring.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long>{
}
