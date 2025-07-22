package org.example.evaluations.evaluation.models;

import jakarta.persistence.Column;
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

    @ManyToOne
    @Column(name = "post_id")
    private InstagramPost post;

    @ManyToOne
    @Column(name = "user_id")
    private InstagramUser user;


    private String text;
}
