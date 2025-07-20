package org.example.evaluations.evaluation.models;

import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

import java.util.List;
import java.util.UUID;

public class InstagramPost {
    @Id
    private UUID id;

    @ManyToOne
    private InstagramPage instagramPage;

    @ManyToOne
    private List<InstagramLike> instagramLikes;

    @ManyToOne
    private List<InstagramComment> instagramComments;

    private String content;
}

