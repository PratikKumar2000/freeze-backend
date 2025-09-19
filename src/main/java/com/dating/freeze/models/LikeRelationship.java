package com.dating.freeze.models;

import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;



@RelationshipProperties
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LikeRelationship {
	
	 @Id
	 @GeneratedValue
	 private Long id;

	 @TargetNode
     private Person targetUser;

     @Property("likeTimestamp")
     private LocalDateTime likeTimestamp;
}
