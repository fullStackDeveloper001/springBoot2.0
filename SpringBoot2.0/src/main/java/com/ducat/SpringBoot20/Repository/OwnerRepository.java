package com.ducat.SpringBoot20.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ducat.SpringBoot20.Model.Owner;

@Repository
public interface OwnerRepository extends JpaRepository<Owner,Integer> {

    
}  