package org.example.evaluations.evaluation.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "INSTAGRAM_POST")
public class InstagramPost {
    @Id
    private UUID id;

    @Column(name = "instagram_page_id")
    private InstagramPage instagramPage;

    @OneToMany
    private List<InstagramLike> instagramLikes;

    @OneToMany
    private List<InstagramComment> instagramComments;

    private String content;
}

