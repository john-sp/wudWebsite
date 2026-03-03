package edu.wisc.union.websiteBackend.jpa;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "steamGames")
@Getter
@Setter
public class SteamGame {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "steam_game_gen")
    @SequenceGenerator(name = "steam_game_gen", sequenceName = "steam_game_seq")
    @Column(name = "id", nullable = false)
    private Long id;

    private String steamAppId;

    private String name;
    @Column(length = 512)
    @Size(max = 512)
    private String description;
    private String imageUrl;
    private Integer checkoutCount;
    private String internalNotes;
    private Boolean windows;
    private Boolean macos;
    private Boolean linux;

    @Column(updatable = false)
    @org.hibernate.annotations.CreationTimestamp
    private LocalDateTime createdAt;
}
