package org.example.evaluations.evaluation.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
public class InstagramComment {
    @Id
    private UUID id;

    @ManyToOne
    private InstagramPost post;

    @ManyToOne
    private InstagramUser user;


    private String text;
}
