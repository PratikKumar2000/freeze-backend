package com.dating.freeze.models;

import java.time.LocalDateTime;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@RelationshipProperties
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchRelationship {
	
	@Id
	 @GeneratedValue
	 private Long id;

    @TargetNode
    private Person targetUser;

    @Property("matchLevel")
    private Integer matchLevel; 
    
    @Property("matchTimestamp")
    private LocalDateTime matchTimestamp; 

}
