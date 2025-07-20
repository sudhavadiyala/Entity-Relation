package org.example.evaluations.evaluation.models;

import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.util.List;
import java.util.UUID;

public class InstagramPost {
    @Id
    private UUID id;

    private InstagramPage instagramPage;

    @OneToMany
    private List<InstagramLike> instagramLikes;

    @OneToMany
    private List<InstagramComment> instagramComments;

    private String content;
}

