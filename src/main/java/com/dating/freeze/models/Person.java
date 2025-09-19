package com.dating.freeze.models;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;
import java.util.Set;
import java.util.HashSet;

@Node("Person")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Person {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@Version
    private Long version;
	
	
	@Relationship(type = "LIKED", direction = Relationship.Direction.OUTGOING)
    private Set<Person> likedUsers = new HashSet<>();

    @Relationship(type = "MATCHED", direction = Relationship.Direction.OUTGOING)
    private Set<Person> matchedUsers = new HashSet<>();

}
