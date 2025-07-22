package org.example.evaluations.evaluation.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
@Entity
@Table(name = "INSTAGRAM_PAGE")
public class InstagramPage {
    @Id
    private UUID id;

    @OneToMany(mappedBy = "instagramPage")
    private Set<InstagramPost> posts = new HashSet<>();

    @Column(name = "creator_id")
    private InstagramUser creator;
}

