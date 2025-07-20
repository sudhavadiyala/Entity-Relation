package org.example.evaluations.evaluation.models;

import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class InstagramPage {
    @Id
    private UUID id;

    @OneToMany
    private Set<InstagramPost> posts = new HashSet<>();

    private InstagramUser creator;
}

