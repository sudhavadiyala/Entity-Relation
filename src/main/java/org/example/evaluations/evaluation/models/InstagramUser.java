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

    @OneToMany(mappedBy = "creator")
    private Set<InstagramPage> pages = new HashSet<>();

    @OneToMany(mappedBy = "instagramUser")
    private List<InstagramLike> instagramLikes = new ArrayList<>();

    @OneToMany(mappedBy = "instagramUser")
    private List<InstagramComment> instagramComments = new ArrayList<>();
}
