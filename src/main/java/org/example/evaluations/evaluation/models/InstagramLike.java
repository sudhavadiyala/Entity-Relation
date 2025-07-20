package org.example.evaluations.evaluation.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "INSTAGRAM_LIKE")
public class InstagramLike {
    @Id
    private UUID id;

    private InstagramPost post;

    private InstagramUser user;
}
