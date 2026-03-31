package com.atm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.atm.entity.Atm_machine;

public interface ATMRepository extends JpaRepository<Atm_machine, Long> {

}
