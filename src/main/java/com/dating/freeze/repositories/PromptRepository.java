package com.dating.freeze.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dating.freeze.models.Prompt;


@Repository
public interface PromptRepository extends JpaRepository<Prompt, Long>{

}
