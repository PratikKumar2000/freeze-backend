package com.dating.freeze.repositories;

import java.util.List;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.dating.freeze.models.LikeRelationship;
import com.dating.freeze.models.MatchRelationship;
import com.dating.freeze.models.Person;

@Repository
public interface PersonRepository extends Neo4jRepository<Person, Long>{

	@Query("MATCH (u:Person)-[r:LIKED]->(l:Person) WHERE u.id = $userId RETURN r")
    List<LikeRelationship> findLikedUsers(Long userId);

    @Query("MATCH (u:Person)-[r:MATCHED]->(l:Person) WHERE u.id = $userId RETURN r")
    List<MatchRelationship> findMatchedUsers(Long userId);
    
    @Query("MATCH (a:Person {id: $userId})-[:LIKED]->(b:Person)-[:LIKED]->(c:Person) "
    	     + "WHERE NOT (a)-[:LIKED]->(c) "
    	     + "RETURN DISTINCT c")
    	List<Person> recommendedLikedPersons(@Param("userId") Long userId);
    
    @Query("MATCH (a:Person {id: $userId})-[:MATCHED]->(b:Person)-[:MATCHED_WITH]->(c:Person) "
    	     + "WHERE NOT (a)-[:MATCHED]->(c) "
    	     + "RETURN DISTINCT c")
    	List<Person> recommendedMatchedPersons(@Param("userId") Long userId);
    
    @Query("MATCH (a:Person {id: $userId})-[:LIKED|MATCHED]->(b:Person)-[:LIKED|MATCHED]->(c:Person) "
    	     + "WHERE NOT (a)-[:LIKED|MATCHED]->(c) "
    	     + "RETURN DISTINCT c")
    	List<Person> recommendedLikedAndMatchedPersons(@Param("userId") Long userId);
    
    @Query("MATCH (a:Person {id: $userId1}), (b:Person {id: $userId2}) "
    	     + "MERGE (a)-[:LIKED]->(b)")
    	void createLikedRelationship(@Param("userId1") Long userId1, @Param("userId2") Long userId2);
    
    @Query("MATCH (a:Person {id: $userId1}), (b:Person {id: $userId2}) "
    	     + "MERGE (a)-[:MATCHED]->(b) "
    	     + "MERGE (b)-[:MATCHED]->(a)")
    	void createMatchedRelationship(@Param("userId1") Long userId1, @Param("userId2") Long userId2);
}
