package org.example.evaluations.evaluation.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "INSTAGRAM_COMMENT")
public class InstagramComment {
    @Id
    private UUID id;

    private InstagramPost post;

    private InstagramUser user;

    private String text;
}
