package org.example.evaluations.evaluation.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.*;

@Entity
@Table(name = "INSTAGRAM_USER")
public class InstagramUser {
    @Id
    private UUID id;

    private String name;

    @OneToMany
    private Set<InstagramPage> pages = new HashSet<>();

    @OneToMany
    private List<InstagramLike> instagramLikes = new ArrayList<>();

    @OneToMany
    private List<InstagramComment> instagramComments = new ArrayList<>();
}
