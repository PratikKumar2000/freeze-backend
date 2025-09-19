package com.dating.freeze.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dating.freeze.models.Comment;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long>{

}
