package com.dating.freeze.repositories;

import org.springframework.stereotype.Repository;

import com.dating.freeze.models.Interest;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface InterestRepository extends JpaRepository<Interest, Long>{

}
