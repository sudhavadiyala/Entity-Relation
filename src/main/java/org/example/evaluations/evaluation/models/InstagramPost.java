package org.example.evaluations.evaluation.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;
import java.util.UUID;

@Entity
public class InstagramPost {
    @Id
    private UUID id;

    private InstagramPage instagramPage;

    @OneToMany(mappedBy = "instagramPost")
    private List<InstagramLike> instagramLikes;

    @OneToMany(mappedBy = "instagramPost")
    private List<InstagramComment> instagramComments;

    private String content;
}

